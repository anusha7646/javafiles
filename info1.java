import java.io.*;//getter and setter method

class student
{
   private int rollno;
   private String name;
   private int mark;

   //getters  
   public int getRollno()
   {
      return rollno;
   }
   public String getName()
   {
      return name;
   }
   public int getMark()
   {
      return mark;
   }
  
   //setters
   public void setRollno(int rollno)
   {
      this.rollno=rollno;
   }
   public void setName(String name)
   {
      this.name=name;
   }
   public void setMark(int mark)
   {
      this.mark=mark;
   }
}
class info1
{
   public static void main(String[] args)
   {
      student s1=new student();
      s1.setRollno(101);
      s1.setName("Anu");
      s1.setMark(95);

      System.out.println("Student Roll No:"+s1.getRollno());
      System.out.println("Student Name:"+s1.getName());
      System.out.println("Student Mark:"+s1.getMark());
   }
}