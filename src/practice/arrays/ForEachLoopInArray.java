package practice.arrays;

import java.util.Scanner;
import java.util.Arrays;
public class ForEachLoopInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for (int[] i:arr) {
            for(int j : i){
                j = sc.nextInt();

            }
        }

        for (int[] i:arr) {
            for (int j : i) {
                System.out.println(arr);
                System.out.println(Arrays.deepToString(arr));
            }
        }
    }
}
