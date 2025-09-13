package gfg160;

import java.util.Arrays;

public class ReverseAnArray {
    public void reverseArray(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");

        }
    }

    public static void main(String[] args) {
        ReverseAnArray r = new ReverseAnArray();
        int[] arr = {75, 79, 39, 95, 46, 32, 21};
        r.reverseArray(arr);

    }
}
