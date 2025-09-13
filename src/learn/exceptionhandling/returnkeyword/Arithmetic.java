package learn.exceptionhandling.returnkeyword;

import java.util.Scanner;

public class Arithmetic {
    Scanner sc = new Scanner(System.in);
    int i = sc.nextInt();
    int y = sc.nextInt();

       int div(){
           try{
               System.out.println(i / y);
           }

           catch (Exception e){
               System.out.println("Can't divided by 0");
           }
           finally {
               return i;
           }
       }
}
