"""Inspect Java, C, C++, and Python projects from the command line."""

from __future__ import annotations

import argparse
import json
import os
from collections import Counter
from dataclasses import asdict, dataclass
from pathlib import Path


LANGUAGE_EXTENSIONS = {
    ".java": "Java",
    ".c": "C",
    ".h": "C",
    ".cc": "C++",
    ".cpp": "C++",
    ".cxx": "C++",
    ".hpp": "C++",
    ".py": "Python",
}

PROJECT_MARKERS = {
    "pom.xml": "Java",
    "build.gradle": "Java",
    "build.gradle.kts": "Java",
    "CMakeLists.txt": "C/C++",
    "Makefile": "C/C++",
    "pyproject.toml": "Python",
    "setup.py": "Python",
    "requirements.txt": "Python",
}

IGNORED_DIRECTORIES = {
    ".git",
    ".idea",
    ".venv",
    "__pycache__",
    "bin",
    "build",
    "dist",
    "node_modules",
    "target",
    "venv",
}


@dataclass
class Project:
    path: str
    kind: str
    files: int
    source_files: dict[str, int]
    markers: list[str]
    commands: list[str]


def iter_files(root: Path):
    """Yield files while pruning directories that are not project sources."""
    for current, directories, filenames in os.walk(root):
        directories[:] = sorted(
            directory
            for directory in directories
            if directory not in IGNORED_DIRECTORIES and not directory.startswith(".")
        )
        current_path = Path(current)
        for filename in sorted(filenames):
            yield current_path / filename


def project_kind(source_languages: set[str], markers: list[str]) -> str:
    marker_languages = {PROJECT_MARKERS[marker] for marker in markers}
    languages = marker_languages | source_languages
    if "C/C++" in languages or ("C" in languages and "C++" in languages):
        languages.discard("C")
        languages.discard("C++")
        languages.add("C/C++")
    return ", ".join(sorted(languages))


def commands_for(kind: str, markers: list[str]) -> list[str]:
    commands = []
    if "Java" in kind:
        if "pom.xml" in markers:
            commands.append("mvn test")
        elif "build.gradle" in markers or "build.gradle.kts" in markers:
            commands.append("gradle build")
        else:
            commands.append("javac <File.java> && java <ClassName>")
    if "C/C++" in kind:
        if "CMakeLists.txt" in markers:
            commands.append("cmake -S . -B build && cmake --build build")
        elif "Makefile" in markers:
            commands.append("make")
        else:
            commands.append("g++ <source.cpp> -o app")
    if "Python" in kind:
        if "pyproject.toml" in markers:
            commands.append("python -m pytest")
        else:
            commands.append("python <script.py>")
    return commands


def discover(root: Path) -> list[Project]:
    files_by_directory: dict[Path, list[Path]] = {}
    for file_path in iter_files(root):
        files_by_directory.setdefault(file_path.parent, []).append(file_path)

    projects = []
    for directory, files in sorted(files_by_directory.items()):
        source_files = Counter(
            LANGUAGE_EXTENSIONS[file.suffix.lower()]
            for file in files
            if file.suffix.lower() in LANGUAGE_EXTENSIONS
        )
        markers = sorted(file.name for file in files if file.name in PROJECT_MARKERS)
        if not source_files and not markers:
            continue

        kind = project_kind(set(source_files), markers)
        relative_path = "." if directory == root else str(directory.relative_to(root))
        projects.append(
            Project(
                path=relative_path,
                kind=kind,
                files=len(files),
                source_files=dict(sorted(source_files.items())),
                markers=markers,
                commands=commands_for(kind, markers),
            )
        )
    return projects


def print_report(root: Path, projects: list[Project], details: bool) -> None:
    print(f"Project Explorer: {root.resolve()}")
    print(f"Found {len(projects)} project area(s).")
    if not projects:
        print("No Java, C, C++, or Python source files were found.")
        return

    for number, project in enumerate(projects, start=1):
        print(f"\n{number}. {project.path} [{project.kind}]")
        print(f"   Files: {project.files} | Sources: {project.source_files}")
        if project.markers:
            print(f"   Markers: {', '.join(project.markers)}")
        print(f"   Try: {project.commands[0]}")
        if details and len(project.commands) > 1:
            for command in project.commands[1:]:
                print(f"        {command}")


def main() -> None:
    parser = argparse.ArgumentParser(
        description="Explore Java, C, C++, and Python projects."
    )
    parser.add_argument(
        "root",
        nargs="?",
        type=Path,
        default=Path.cwd(),
        help="directory to inspect (default: current directory)",
    )
    parser.add_argument(
        "--details",
        action="store_true",
        help="show every suggested command",
    )
    parser.add_argument(
        "--json",
        action="store_true",
        help="print machine-readable JSON",
    )
    args = parser.parse_args()
    root = args.root.resolve()
    if not root.is_dir():
        parser.error(f"not a directory: {root}")

    projects = discover(root)
    if args.json:
        print(json.dumps([asdict(project) for project in projects], indent=2))
    else:
        print_report(root, projects, args.details)


if __name__ == "__main__":
    main()