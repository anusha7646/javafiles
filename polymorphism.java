import java.io.*;// abstract class

abstract class vehicle
{
   public abstract void start();
   public abstract void stop();
}
class bike extends vehicle
{
   public void start()
   {
      System.out.println("Bike start");
   }   
   public void stop()
   {
      System.out.println("Bike stop");
   }
}
class abstexpl
{
   public static void main(String []args)
   {
      vehicle b=new bike();
      b.start();
      b.stop();
   }
} 
--------------------------------------------------------------------------------------

import java.io.*;//virtual class

class employee
{
   public void calculatesalary()
   {
      System.out.println("Employee salary: 20000");
   }
}
class developer extends employee
{
   public void calculatesalary()
   {
      System.out.println("Developer salary:40000");
   }
}
class manager extends employee
{
   public void calculatesalary()
   {
      System.out.println("Manager salary:60000");
   }
}
class virtexpl
{
   public static void main(String []args)
   {
      developer d1=new developer();
      manager m1=new manager();
     
      d1.calculatesalary();
      m1.calculatesalary();
   }
}
