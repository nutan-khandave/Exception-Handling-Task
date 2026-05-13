//Task-2 Bank Withdrawal Validation
package exception.example;

class InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String msg) 
    {
        super(msg);
    }
}

class BankApp 
{
    double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException 
    {
        if (amount > balance)
        {
            throw new InsufficientBalanceException("Insufficient Balance");
        } else
        {
            balance -= amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }
}

public class BankAccount 
{
    public static void main(String[] args)
    {
        BankApp account = new BankApp();

        try 
        {
            account.withdraw(6000); 
        } catch (InsufficientBalanceException e) 
        {
            System.out.println(e.getMessage());
        }
    }
}