package demo;

public class FibonacciSeries {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int c = 1;
        int size = 16;
        for (int i = 0; i <= size; i++){
            System.out.print(a + " ");
            a = b;
            b = c;
            c = a + b;
        }
    }
}
