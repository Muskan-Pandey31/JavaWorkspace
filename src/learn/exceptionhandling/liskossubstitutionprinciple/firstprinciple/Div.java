package learn.exceptionhandling.liskossubstitutionprinciple.firstprinciple;

public class Div extends Demo {


/*

     If a parent class method throws a checked exception, then:-

      1. Throw the same exception
      2. Throw a subclass (narrower) exception
      3. Not throw any exception at all
      ❌ But it cannot throw a broader or new checked exception


 */

    public void toSolve() throws NegativeArraySizeException{
        try{
            int[] x = new int[-3];
        }
        catch (NegativeArraySizeException n){
            System.out.println("Can't give negative size to an array");

        }
    }
}
