package practice.arrays;

public class FindMin {
    public static void main(String[] args) {
        int[] n = {10, 11, 9, 8, 15};
        int min = n[0];
        for (int i = 1; i < n.length; i++){
            if (min > n[i] ) {
                min = n[i];
            }

        }
        System.out.println("Min value:" + min);
    }
}
