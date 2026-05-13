//Task 5 — Custom Exception: InvalidSalaryException
package exception.example;

import java.util.Scanner;

// Custom Exception
class InvalidSalaryException extends Exception
{
    InvalidSalaryException(String message)
    {
        super(message);
    }
}
public class Salary
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary:");
        int salary = sc.nextInt();

        try
        {
            if(salary < 10000)
            {
                throw new InvalidSalaryException("Salary too low");
            }
            else
            {
                System.out.println("Salary accepted");
            }
        }
        catch(InvalidSalaryException e)
        {
            System.out.println(e.getMessage());
        }
    }
}