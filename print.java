import java.util.Scanner;


public class print {
    public static void main(String args[]) {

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
                break;

            case 2:
                int b;
                b=(purchaseamount*20)/100;
                System.out.println(b);
                break;

            case 3:
                int c;
                c=(purchaseamount*5)/100;
                System.out.println(c);
                break;

            default:
                System.out.println("Invalid product category");
                break;
        }
    }
    else
    {
        System.out.println("nill");
        
        
    }


    }

    public string GetDiscount(int purchaseamount, int productnumber)
    {
        if(purchaseamount<5000)
        {
            return "Your are not eligible";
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
                    return a;

                case 2:
                    int b;
                    b=(purchaseamount*20)/100;
                    return b;

                case 3:
                    int c;
                    c=(purchaseamount*5)/100;
                    return c;

                default:
                    return "Invalid product category";
                    
            }
        }
        else
        {
            return "nill";
            
            
        }
    }
}
