import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//
        System.out.println("Enter the string:");//
        String m = sc.nextLine();

        int len=m.length();
        //SAKTHI-> 6        
        for (int i = len-1; i >= 0; i--) {            
            System.out.println(m.charAt(i));
        }   

    }

}
/*
public class reverseString
{
    public reverseString()
    {

    }
    public String reverse()
    {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String m = sc.nextLine();

        int len=m.length();
        //SAKTHI-> 6        
        for (int i = 6; i ==1; i--) {
            System.out.println(m.charAt((i)));
        }        
        return "x";
    }   
};


public class Dice
{
    public Dice()
    {

    }

    public void play()
    {
        Random random = new Random();

        int number=0;
                

        do{
            number = random.nextInt(1,7); // 0 to 99
            System.out.println(number);
        }while(number==1);

        System.out.println("It is over");
    }

}
*/