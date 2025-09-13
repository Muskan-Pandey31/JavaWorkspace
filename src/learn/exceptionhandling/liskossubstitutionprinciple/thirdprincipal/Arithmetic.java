package learn.exceptionhandling.liskossubstitutionprinciple.thirdprincipal;

import java.util.Scanner;

public class Arithmetic {
    Scanner sc = new Scanner(System.in);
    int i = sc.nextInt();
    int y = sc.nextInt();
    void toSolve() throws ArithmeticException{
        try {
            System.out.println(i / y);
        }
        catch(ArithmeticException a){
            System.out.println("Can't divided by 0");
        }

        finally {
            System.out.println("****** Connection Disconnected ******");
        }
    }
}
