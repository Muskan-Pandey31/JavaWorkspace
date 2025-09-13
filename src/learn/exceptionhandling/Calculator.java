package learn.exceptionhandling;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        System.out.println("****** Connection Established ******");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        try {

            int add = a + b;
            int sub = a - b;
            int mul = a * b;
            int div = a / b;

            System.out.println(" Addition: "+ add);
            System.out.println(" Subtraction: "+ sub);
            System.out.println(" Multiplication: "+ mul);
            System.out.println(" Division: "+ div);
        }
        catch (Exception e){

            System.out.println("Divided by 0");

        }

        System.out.println("****** Connection Terminated ******");

    }


}
