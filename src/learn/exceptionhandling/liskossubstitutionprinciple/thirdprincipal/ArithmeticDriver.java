package learn.exceptionhandling.liskossubstitutionprinciple.thirdprincipal;

import learn.exceptionhandling.liskossubstitutionprinciple.thirdprincipal.Arithmetic;

public class ArithmeticDriver {
    public static void main(String[] args) {
        System.out.println("****** Connection Established ******");
        Arithmetic a = new Arithmetic();
        try {
            a.toSolve();

        }
        catch (Exception e){
            System.out.println("Don't try to divide by 0");

        }

        Array a1 = new Array();
        a1.toSolve();

    }
}
