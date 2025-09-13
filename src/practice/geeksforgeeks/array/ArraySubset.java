package practice.geeksforgeeks.array;

import java.util.Arrays;

public class ArraySubset {

    public boolean isSubset(int a[], int b[]) {
        // Your code here

        if(Arrays.toString(a) == Arrays.toString(b)){
//            return true;
            System.out.println("True");
        }
        return false;

    }
    public static void main(String[] args) {
        ArraySubset as = new ArraySubset();
        as.isSubset(new int[]{11, 7, 1, 13, 21, 3, 7, 3}, new int[]{11, 3, 7, 1, 7});

    }
}
