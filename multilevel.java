import java.io.*;

class myclass1
{
   public int a,b,c;
   public void initialize()
   {
      a=100;
      b=200;
   }
   public void display1()
   {
      c=a+b;
      System.out.println("Result:"+c);
   }
}
class myclass2 extends myclass1
{
    public void display2()
    {
    c=a-b;
    System.out.println("Subtraction:"+c);  
    }
}
class myclass3 extends myclass2
{
    public void display3()
    {
      c=a*b;
      System.out.println("Multiply:"+c);
    }
}
class multilevel
{
   public static void main(String []args)
   {
     myclass3 m3=new myclass3();
     m3.initialize();
     m3.display1();
     m3.display2();
     m3.display3();
   }
}





