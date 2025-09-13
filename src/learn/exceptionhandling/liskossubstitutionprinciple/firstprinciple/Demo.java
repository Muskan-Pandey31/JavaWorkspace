package learn.exceptionhandling.liskossubstitutionprinciple.firstprinciple;

public class Demo {
   public void toSolve() throws ArithmeticException {

       int a = 10;
       int b = 0;

       try {
           System.out.println(a / b);

       } catch (ArithmeticException arithmeticException) {
           System.out.println("Can't divided by 0");

       }

    }

}
