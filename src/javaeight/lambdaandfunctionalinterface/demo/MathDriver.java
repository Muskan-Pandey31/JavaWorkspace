package javaeight.lambdaandfunctionalinterface.demo;

public class MathDriver implements Maths {
    @Override
    public int tryOperations(int x) {
        return x * x;
    }

    public static void main(String[] args) {
        Maths m = x ->  x * x;
        System.out.println(m.tryOperations(3));

        m = x -> x + x;
        System.out.println(m.tryOperations(6));

        m = x -> x ;
        System.out.println(m.tryOperations(11));

        m = x -> x - x;
        System.out.println(m.tryOperations(21));

        m = x -> x / x;
        System.out.println(m.tryOperations(2));

        try {
            m = x -> x / x;
            System.out.println(m.tryOperations(0));
        }
        catch (ArithmeticException e){
            System.out.println("Can't divided by zero");

        }
    }
}
