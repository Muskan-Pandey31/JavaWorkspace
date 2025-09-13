package learn.exceptionhandling.threewaystohandleexception;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


// ✅ 1. Handling the Exception:- Catching the exception using a try-catch block in the same method where it occurs.

public class HandlingTheException {
    void alpha() throws Exception { // Ducking the exception using "throws" keyword
        System.out.println("Inside alpha");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        try {
            System.out.println(a / b);
        }

        catch (Exception e){
            System.out.println("Divided by 0"); // Here the exception has been handled
            throw new ArithmeticException(); // Here again throw the exception
        }

//      after using "throw" the remaining code which will come after "throw" will not be executed
//        System.out.println("Leaving alpha");

        finally{
            System.out.println("Inside finally");
        }

/*        The speciality of finally block is it will always be executed irrespective of whether the
          exception raised or not raised and whether handled or not handled. */

    }
}
