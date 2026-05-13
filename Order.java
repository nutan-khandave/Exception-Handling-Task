//Task 6 — Online Order Quantity Check
package exception.example;

import java.util.Scanner;

public class Order 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the quantity of the order :");
		int quantity = sc.nextInt();
		
		try
		{
			if(quantity<=0)
			{
				throw new Exception("Invalid quantity");
			}
			else
			{
				System.out.println("Order Placed Successfully");
			}
	}catch(Exception e)
		{
		   System.out.println(e.getMessage());
		}
}
}
