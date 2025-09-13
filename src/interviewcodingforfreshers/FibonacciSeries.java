package interviewcodingforfreshers;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int b = 1;
        int c = 1;
        int count = sc.nextInt();

        for (int i = 0; i <= count; i++){
            a = b;
            b = c;
            c = a + b;
            System.out.print(a + " ");


        }
    }
}
