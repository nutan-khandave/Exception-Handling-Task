//Task-3 Password Strength Checker
package exception.example;
import java.util.Scanner;
public class Password 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the password:");
		String password = sc.nextLine();
		
		try {
			if(password.length()<8)
				{
					throw new Exception("Weak Password");
				}
			boolean hasDigit = false;
            for (int i = 0; i < password.length(); i++) 
            {
                if (Character.isDigit(password.charAt(i)))
                {
                    hasDigit = true;
                    break;
                }
            }
            if (!hasDigit) 
	            {
	                throw new Exception("Weak Password");
	            }

            System.out.println("Password Accepted");
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
}
