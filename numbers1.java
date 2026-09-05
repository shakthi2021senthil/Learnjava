import java.util.Scanner;

public class numbers1 {

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter any number");

        int userInput = myObj.nextInt();
        System.out.println("You entered: " + userInput);
        myObj.close();
    }
}

