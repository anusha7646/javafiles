import java.io.*;
import java.util.*;

class InvalidMarkException extends Exception
{
    public InvalidMarkException(String msg)
    {
       super(msg);
    }
}
class studentx1
{
    public static void main(String []args)
    {  
       Scanner s1=new Scanner(System.in); 
       System.out.println("Enter the Name:");
       String name=s1.next();
       System.out.println("Enter the Mark:");
       int mark=s1.nextInt();
      
       try
       { 
       if(mark<0 || mark>100)
       {
           InvalidMarkException e=new InvalidMarkException("Mark must be between 0 and 100");
           throw e;   
       }
       else
       {
          System.out.println("Student Name:"+name);
          System.out.println("Student Mark:"+mark);
       }
       }
       catch(InvalidMarkException ex)
       {
          System.out.println(ex.getMessage());
       }
    }
}