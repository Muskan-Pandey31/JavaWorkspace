package practice.geeksforgeeks;

import java.util.Scanner;

public class PowerOf2 {

    public static boolean isPowerofTwo(int n) {
        // code here
        Scanner sc = new Scanner(System.in);
        int exponent = sc.nextInt();
        Math.pow((int)n, (int)exponent);
        if(n % 2 == 0){
            return true;
        }

        return false;

    }
    public static void main(String[] args) {


    }
}
