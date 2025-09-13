package practice.geeksforgeeks;

import java.util.Scanner;

public class BitwiseOperators {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int a = scn.nextInt();
        int b = scn.nextInt();
        int c = scn.nextInt();

        int d = a ^ a;
        int e = c ^ b;
        int f = a & b;
        int g = c | (a ^ a);
        e = ~ e;

        // Perform all the operations and print in a single line

        System.out.println(d + " " + e + " " + f + " " + g);

    }
}
