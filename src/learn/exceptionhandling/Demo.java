package learn.exceptionhandling;

import java.util.Arrays;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numerator = sc.nextInt();
        int denominator = sc.nextInt();
        int arrSize = sc.nextInt();


        try{
            System.out.println(numerator / denominator);
        }

        catch (Exception e){
            System.out.println("Numerator divided by zero");

        }


        try {
            int[] arr = new int[arrSize];
            System.out.println(Arrays.toString(arr));

        }
        catch (Exception e){
            System.out.println("Array has negative size");
        }
    }
}
