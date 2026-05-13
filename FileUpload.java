//Task 9 — File Upload Size Check
package exception.example;

import java.util.Scanner;

class FileSizeExceededException extends Exception
{
    public FileSizeExceededException(String msg)
    {
        super(msg);
    }
}
public class FileUpload
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file size in MB:");
        int fileSize = sc.nextInt();

        try
        {
            if(fileSize > 10)
            {
                throw new FileSizeExceededException("File size exceeded");
            }

            System.out.println("File uploaded successfully");
        }
        catch(FileSizeExceededException e)
        {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}