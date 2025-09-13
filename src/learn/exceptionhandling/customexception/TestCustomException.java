package learn.exceptionhandling.customexception;

import java.util.Scanner;

public class TestCustomException {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();

    public static void validateAge(int age) throws CheckedException {
        if (age < 18) {
            throw new CheckedException("Age must be 18 or above.");
        }
        System.out.println("You are eligible.");
    }

    public static void div() {
        TestCustomException t = new TestCustomException();


        if(t.b == 0) {
            throw new UncheckedException("denominator can't be 0");
        }
        System.out.println(" b is not equal to zero and we can perform a / b ");
    }

    public static void main(String[] args) {
        try {
            validateAge(16);
        } catch (CheckedException e) {
            System.out.println(" Caught Exception: " + e.getMessage());
        }

        try {
            div();

        }
        catch (ArithmeticException arithmeticException){
            System.out.println(" Caught Exception: " + arithmeticException.getMessage());
        }
    }
}
