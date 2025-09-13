package demo.demo;

public class LambdaExpressionWithFunctionalInterface implements FunctionalInterface {
    @Override
    public void add(int a, int b) {

    }
    public static void main(String[] args) {
       FunctionalInterface f = (a, b) -> System.out.println(a + b);
       f.add(11, 12);

    }


}
