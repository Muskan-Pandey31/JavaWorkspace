package practice.geeksforgeeks.array;

public class LargestElementInArray {

    public static int largest(int[] arr) {
        // code here
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println(max);
        return 0;

    }
    public static void main(String[] args) {
        largest(new int[]{11, 21, 31, 41, 51, 61});

    }
}
