package practice.arrays;

public class Find2Max {
    public static void main(String[] args) {
        int[] n = {10, 11, 9, 8, 15};
        int max = n[0];
        for (int i = 1; i < n.length - 1; i++){
            if (max < n[i]) {
                max = n[i];
            }
            System.out.println("2nd Max value:" + max);
        }
        System.out.println("2nd Max value:" + max);
    }
}
