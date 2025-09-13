package practice.arrays;

import java.util.Arrays;

public class SortingArray {
    public static void main(String[] args) {
        String[] s1 = {"Ivaan", "John", "Helly", "Ricky"};

        Arrays.sort(s1);
        int i = Arrays.binarySearch(s1, "John");

        System.out.println(i);
        System.out.println(Arrays.toString(s1));
    }
}
