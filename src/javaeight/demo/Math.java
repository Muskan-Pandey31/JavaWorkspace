package javaeight.demo;

public class Math implements Arithmetic {

    int x = 10;

    public void print() {
         final int y = 20; // java: local variables referenced from a lambda expression must be final or effectively final
        Arithmetic arithmetic = () -> {
            System.out.println(x);

            System.out.println(y);

            x = 888;
//            y = 999; // CE java: cannot assign a value to final variable y
        } ;
        arithmetic.print();
//        y = 777; // java: cannot assign a value to final variable y
    }

    public static void main(String[] args) {
        Math m = new Math();
        m.x = 61;
        m.print();

    }
}
