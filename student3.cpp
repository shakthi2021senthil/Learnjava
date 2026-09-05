#include<iostream>
using namespace std;

struct student {
    string name;
    int roll;
    float marks;
};

int main() {
    student s1;
    cout << "Enter name: ";
    cin >> s1.name;
    cout << "Enter roll number: ";
    cin >> s1.roll;
    cout << "Enter marks: ";
    cin >> s1.marks;

    cout << "\nStudent Details:\n";
    cout << "Name: " << s1.name << endl;
    cout << "Roll Number: " << s1.roll << endl;
    cout << "Marks: " << s1.marks << endl;

    return 0;
}