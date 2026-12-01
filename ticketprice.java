import java.io.*;
import java.util.*;

class ticketprice{
   public static void main(String []args){
      Scanner a=new Scanner(System.in); 
      System.out.println("Enter the Age:");
      int age=a.nextInt();
      int price=200;
      int ticket_price,discount;
      
      if(age<5){
         ticket_price=0;
         System.out.println("Free");
      }
      if(age>5 && age<=12){
         discount=50*(price/100);
         ticket_price=price-discount;
         System.out.println("Ticket price"+ price);
         
      }
      else if(age>13 && age<=17){
         discount=25*(price/100);
         ticket_price=price-discount;
         System.out.println("Ticket price"+ ticket_price);
      }
      else if(age>18 && age<=59){
         ticket_price=price;
         System.out.println("Full Price" + ticket_price);
      }
      else{
         discount=40*(price/100);
         ticket_price=price-discount;
         System.out.println("Ticket price" + ticket_price);
      }
}
}