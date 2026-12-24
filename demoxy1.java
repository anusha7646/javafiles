import java.io.*;//synchronization 

class mobile
{
  public synchronized void notification(String msg)
  {
    try
    {
       for(int i=0;i<=5;i++)
       {
          System.out.println(msg);
          Thread.sleep(1000);
       }
    }
    catch(InterruptedException ex)
    {
    }
  }
}
class whatsapp extends Thread
{
   mobile m;
   public void run()
   {
      m.notification("WhatsApp Message");
   }
} 
class instagram extends Thread
{
   mobile m;
   public void run()
   {
      m.notification("Instagram Message");
   }
}
class demoxy1
{
   public static void main(String[] args)
   {
      mobile obj=new mobile();
      whatsapp w=new whatsapp();
      instagram i=new instagram();
      
      w.m=obj;
      i.m=obj;
      
      w.start();
      i.start();
   }
}