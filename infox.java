import java.io.*;

class student
{
   public static String college_name="ABC college";
   public String student_name;
   public int roll_number;
   public student(String name,int roll)
   {
      student_name=name;
      roll_number=roll;
   }
   public static void displaycollege()
   {
      System.out.println("College Name:"+ college_name);
   }
   public void displaydetails()
   {
      System.out.println("Student Name:"+student_name);
      System.out.println("Student Roll Number:"+ roll_number);
   }
}
class infox
{
   public static void main(String []args)
   {
      student s1=new student("Anusha",101);
      student s2=new student("Ravi",102);
      s1.displaycollege();
      s1.displaydetails();
     
      s2.displaydetails();
   }
}
