//Task 7 — Login System Validation
package exception.example;
import java.util.Scanner;
class EmptyFieldException extends Exception
{
	public EmptyFieldException(String msg)
	{
		super(msg);
	}
}
public class Login_System 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the username and password :");
		String username = sc.nextLine();
		String password = sc.nextLine();
		
		  try {
	            if (username == null || username.trim().isEmpty() ||
	                password == null || password.trim().isEmpty())
	            {
	                throw new EmptyFieldException("Fields cannot be empty");
	            } else 
	            {
	                System.out.println("Login Successful");
	            }
	        } catch (EmptyFieldException e) 
		  {
	            System.out.println(e.getMessage());
	      }
	}
}
