package gfg160;

import java.util.Arrays;

public class SecondLargestElement {
    static int getSecondElement(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);


        for (int i = n - 2; i >= 0; i--){
            if(arr[i] != arr[n-1]){

                return arr[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 12, 35, 1, 10, 34, 1, 45 };
        System.out.println(getSecondElement(arr));
    }
}
