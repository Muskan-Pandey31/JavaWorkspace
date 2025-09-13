package interviewcodingforfreshers;


public class SumOfAllElementsOfArray {
    public static void main(String[] args) {
        int[] arr = {21, 31, 11, 61, 51, 6};
        int sum = 0;
        for (int i = 0; i < arr.length; i++){
            sum += arr[i];

        }

        System.out.println(sum);

    }

}
