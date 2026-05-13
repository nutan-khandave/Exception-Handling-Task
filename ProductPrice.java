//Task 10 — Product Price Validation
package exception.example;

import java.util.Scanner;

public class ProductPrice
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product price:");
        double price = sc.nextDouble();

        try
        {
            if(price <= 0)
            {
                throw new Exception("Invalid Price");
            }

            System.out.println("Product added successfully");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
