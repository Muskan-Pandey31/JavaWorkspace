package practice.arrays;

import java.util.Arrays;

public class ArraysEqualityComparison {
    public static void main(String[] args) {
        String[ ] s1 = {"Ivaan", "Johhn", "Helly", "Ricky"};
        String[ ] s2 = {"Deep", "Shubh", "Herry", "Micky"};
        String[ ] s3 = {"Ivaan", "John", "Helly", "Ricky"};
        System.out.println(Arrays.equals(s1, s2)); // Output : false
        System.out.println(Arrays.equals(s1, s3)); // Output : true
    }
}
