package learn.exceptionhandling;

import java.util.Arrays;
import java.util.Scanner;

public class MultipleCatchBlock {
    public static void main(String[] args) {

        System.out.println("****** Connection Established ******");

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int size = sc.nextInt();

/*      In Java, only one catch block runs per exception because once an exception is caught,
        the rest of the catch blocks are skipped.
        This is by design — Java stops searching once it finds the first matching handler.
 */
        try {

//          When an exception is thrown inside the try block...

            System.out.println(x / y);
            int[] arr = new int[size];
            System.out.println(Arrays.toString(arr));


//        Java looks for the first catch block whose parameter type matches the exception.


        } catch (ArithmeticException a) {

            System.out.println("Divided by 0");

//        Once a matching block is found, that block runs, and all others are skipped.

        } catch (NegativeArraySizeException n) {

            System.out.println("Negative array size");

        } catch (Exception e) {

            System.out.println(e);

        }

//      Execution continues after the try-catch block (or enters finally, if used).

        System.out.println("****** Connection Terminated ******");

    }

}
