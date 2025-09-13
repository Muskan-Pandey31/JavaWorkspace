package learn.object.tostringmethod;

import java.util.Arrays;
public class Demo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        String s = Arrays.toString(arr);
        System.out.println(s);
    }
}
