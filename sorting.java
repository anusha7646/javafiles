import java.io.*;
import java.util.*;

class sorting{
   public static void main(String []args){
      System.out.println("Bubble Sort Implementation");
      int []arr=new int[5];
      Scanner a=new Scanner(System.in);
      
      for(int i=0;i<arr.length;i++){
          System.out.println("Enter the number:");
          arr[i]=a.nextInt();
      }
      
      for(int i=0;i<arr.length;i++){
         for(int j=0;j<arr.length-1;j++){
           if(arr[j]>arr[j+1])
           {
            int temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
           }
        }
     }
     System.out.println("Sorted Array:");
     for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
     }
     a.close();
     
}
}