package javaeight.lambdaandfunctionalinterface.demo;

public class ArithmeticDriver implements Arithmetic {
    @Override
    public void sum(int a, int b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        Arithmetic arithmetic = (a, b)-> System.out.println(a + b);
        arithmetic.sum(11, 31);

    }

}
