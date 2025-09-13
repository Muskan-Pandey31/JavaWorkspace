package learn.exceptionhandling.liskossubstitutionprinciple.thirdprincipal;

public class Array extends Arithmetic {

    @Override
    public void toSolve() throws NegativeArraySizeException {

        try{
            int[] x = new int[-6];
        }
        catch (NegativeArraySizeException n){
            System.out.println("Can't assign negative size to array");
        }
    }
}
