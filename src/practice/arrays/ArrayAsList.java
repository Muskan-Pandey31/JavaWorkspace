package practice.arrays;

import java.util.Arrays;
import java.util.List;

public class ArrayAsList {
    public static void main(String[] args) {
        String[ ] myArray = {"George" , "Jack" , "Ryan"};
        List<String> myList = Arrays.asList(myArray);
        System.out.println(myList);

        int[] x = new int[10];
        int[] y = new int[20];
        System.out.println(Arrays.toString(x));
        System.out.println(Arrays.toString(y));
        x = y;
        y = x;
        System.out.println(Arrays.toString(x));
        System.out.println(Arrays.toString(y));
    }
}
