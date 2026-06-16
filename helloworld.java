import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import javax.security.auth.Subject;

public class helloworld {
    
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);  // Create a Scanner object
    
    

    System.out.println("Enter the customer name:");
    String customername=myObj.nextLine();
    
    

    
    

    System.out.println("Enter the purchase amount:");
    int purchaseamount=Integer.parseInt(myObj.nextLine());
    if(purchaseamount<5000)
    {
        System.out.println("Your are not eligible");
    }
    else if(purchaseamount>5000)
    {
        System.out.println("You are eligible");
        System.out.println("Enter the Product category amount:");
        int productnumber=Integer.parseInt(myObj.nextLine());

        switch(productnumber){
            case 1:
                int a;
                a=(purchaseamount*10)/100;
                System.out.println(a);

                case 2:
                    int b;
                    b=(purchaseamount*20)/100;
                    System.out.println(b);

                case 3:
                    int c;
                    c=(purchaseamount*5)/100;
                    System.out.println(c);
                    break;
        }
    }
    else
    {
        System.out.println("nill");
    }

  

    int userInput = Integer.parseInt( myObj.nextLine());

    

    System.out.println("Enter the number:");
     
    if (userInput%2==0)
    {
        System.out.println("The number is even");
    }
    else 
    {
        System.out.println("The number is odd");

    }

    String result = (userInput%2 ==0) ? "The number is even " : "The number is odd.";

    if (userInput == 1)
    {

    }
    else if(userInput ==2)
    {

    }
    else if (userInput == 3)
    {

    }
    else
    {

    }

    switch(userInput)
    {
        case 1:
            //skldlf//s
        case 2:
            //
        case 3:

            //
        default:
            //
    }
    System.out.println(result);

    }

    public static int Add(int FirstNumber,int SecondNumber ) {
        return FirstNumber+SecondNumber;
    }
    
    public static int Subtract(int FirstNumber , int SecondNumber) {
        return (FirstNumber-SecondNumber);
    }
    
}



public static class student
{
    string name;
    LocalDate DoB;
    
    string[] Subjects = {"Tamil","Enlgish","Maths"};
    
    ArrayList<string> _subjects = new ArrayList<>();
    ArrayList<Integer> _marks = new ArrayList<>();

    public main()
    {
        _subjects.Add("tamil");
        _subjects.Add("english");

        //+,-,* %
        //x =3
        //x +=3;
        int x ;
        x= 5;
        x=3;
        x +=3; //6
        x *=2;//12

        if(x >= 50 || y <=100)
        {

        }
        else{

        }
String txt = "We are the so-called \"Vikings\" from the north.";
        //procedence
        x = 2 + (3 * 5);//17
    }
    
}
