package learn.demo;

import java.util.Scanner;

public class CompareNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int nod1 = 0;
        int nod2 = 0;
        int nod3 = 0;
        while (a > 0) {
            a = a / 10;
            nod1++;
        }
        while (b > 0) {
            b = b / 10;
            nod2++;
        }
        while (c > 0) {
            c = c / 10;
            nod3++;
        }
        System.out.println(nod1);
        System.out.println(nod2);
        System.out.println(nod3);

        if (nod1 > nod2 && nod1 > nod3) {

            System.out.println(" Animal is greatest: " + nod1);

        } else if (nod2 > nod3 && nod2 > nod1) {

            System.out.println(" B is greatest:" + nod2);

        } else if (nod3 > nod1 && nod3 > nod2) {

            System.out.println(" C is greatest: " + nod3);

        } else {

            System.out.println("Unknown Value");

        }
    }

}
