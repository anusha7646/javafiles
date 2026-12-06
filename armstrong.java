import java.io.*;
import java.util.*;

class armstrong{
   public static void main(String []args){
    for (int num = 100; num <= 999; num++){
    int temp=num;
    int sum=0;
    while(temp>0){
    int digit=temp%10;
    sum=sum+(digit*digit*digit);
    temp=temp/10;
    }
    if(num==sum){
       System.out.println("It is armstrong number");
    }
    else{
       System.out.println("It is not armstrong number");
    }
    }  
}
}
