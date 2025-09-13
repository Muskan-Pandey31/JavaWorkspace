package learn.arrays;

public class SecondLargestElementSecondWay {
    static int getSecondLargestElementSecondWay(int[] arr){
        int n = arr.length;
//        AccessingArrayElements.sort(arr);
        return arr[n - 2];
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        System.out.println(getSecondLargestElementSecondWay(arr));
    }
}
