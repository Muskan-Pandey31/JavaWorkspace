package practice.string;

import java.util.Scanner;

public class CheckOddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a % 2 != 0){
            System.out.println("It's an odd number:" + " " + a);
        }
        System.out.println("It's an even number:" + " " + a);
    }
}
