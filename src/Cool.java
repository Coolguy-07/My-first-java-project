import java.util.Scanner;
import java.util.Random;

public class Cool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int Luckynumber;
        int Laptop = 50000;
        int Phone = 25000;
        int Headphone = 3000;
        int discount = 0;
        int SubTotal = 0;
        int Final_Amount;
        System.out.print("Enter customer name : ");
        String name = scanner.nextLine();
        System.out.print("Enter customer age : ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter the product name : ");
        String Product = scanner.nextLine();
        if (Product.equals("Laptop"))
        {
          System.out.print("How many quantity of Laptops : ");
          int lap = scanner.nextInt();
          SubTotal = lap * Laptop;
          System.out.println("The SubTotal is " + SubTotal);
        }
        else if (Product.equals("Phone"))
        {
            System.out.print("How many quantity of Phones : ");
            int ph = scanner.nextInt();
            SubTotal = ph * Phone;
            System.out.println("The SubTotal is " + SubTotal);
        }
        else if (Product.equals("Headphone"))
        {
            System.out.print("How many headphones : ");
            int hp = scanner.nextInt();
            SubTotal = hp * Headphone;
            System.out.println("The SubTotal is " + SubTotal);
        }
        else
        {
            System.out.print("Invalid input\n");
        }

        Random random = new Random();
        Luckynumber = random.nextInt(100) + 1;
        if  (Luckynumber <= 10)
        {
          System.out.print("The Lucky Number is " + Luckynumber);
          discount = 50;
          System.out.print(" The Discount is 50%\n");
        }
        else if ( Luckynumber <= 30)
        {   if ( Luckynumber > 10)
        {
            System.out.print("The Lucky Number is " + Luckynumber);
            discount = 25;
            System.out.print(" The Discount is 25%\n");
        }
        }
        else if ( Luckynumber <= 60)
        {   if ( Luckynumber > 30)
        {
            System.out.print("The Lucky Number is " + Luckynumber);
            discount = 10;
            System.out.print(" The Discount is 10%\n");
        }
        }
        else if ( Luckynumber <= 100)
        {   if ( Luckynumber > 60)
        {
            System.out.print("The Lucky Number is " + Luckynumber);
            discount = 0;
            System.out.print(" The Discount is 0%\n");
        }
        }
        if (age < 18)
        {
            discount = discount + 5;
        }
        else if (age > 60)
        {
            discount = discount + 15;
        }
        else
        {
            System.out.print("Nope your not getting extra discount\n");
        }
        if (discount == 0)
        {
            Final_Amount = SubTotal;
            System.out.print("The Final Amount is " + Final_Amount);

        }
        if ( discount != 0)
        {
            Final_Amount = SubTotal - (SubTotal * discount / 100);
            System.out.print("The Final Amount is " + Final_Amount);
        }
        scanner.close();
    }
}
