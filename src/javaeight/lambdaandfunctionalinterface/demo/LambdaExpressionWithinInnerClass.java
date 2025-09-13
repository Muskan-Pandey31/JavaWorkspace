package javaeight.lambdaandfunctionalinterface.demo;

public class LambdaExpressionWithinInnerClass {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {for(int i = 0; i<= 16; i++) {
            System.out.println("Hello World");
        }
        });

        t.start();
        for (int i = 0; i <= 6; i++){
            System.out.println("Bonjour");
        }
    }
}
