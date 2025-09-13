package practice.geeksforgeeks.array;

public class RotateArrayByOne {

    public void rotate(int[] arr) {
        // code here

        int j;

        for(int i = 0; i < arr.length; i++){
                j = i + 1;
            System.out.print(j +" ");
        }
//        System.out.println(j);
    }
    public static void main(String[] args) {
        RotateArrayByOne r = new RotateArrayByOne();
        r.rotate(new int[]{1, 2, 3, 4, 5, 6});
    }
}
