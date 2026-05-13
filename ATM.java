//Task 8 — ATM Pin Validation
package exception.example;
import java.util.Scanner;
class InvalidPinException extends Exception
{
    public InvalidPinException(String msg)
    {
        super(msg);
    }
}
public class ATM
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ATM PIN:");
        String pin = sc.nextLine();

        try
        {
            if(pin.length() != 4)
            {
                throw new InvalidPinException("Invalid PIN");
            }

            System.out.println("Access Granted");
        }
        catch(InvalidPinException e)
        {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
