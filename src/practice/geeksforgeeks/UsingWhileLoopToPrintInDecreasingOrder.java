package practice.geeksforgeeks;

import java.util.Scanner;

public class UsingWhileLoopToPrintInDecreasingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for(int i = x; i >= 0; i--){
            System.out.print(i +" ");
        }
    }
}
