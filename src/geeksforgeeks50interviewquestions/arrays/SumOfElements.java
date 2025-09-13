package geeksforgeeks50interviewquestions.arrays;

public class SumOfElements {
    public static void main(String[] args) {
        int[] arr = {21, 334, 43, 21, 44, 31, 61};
        int sum = 0;
        for (int i = 0; i <= arr.length - 1; i++) {
            sum += arr[i];
        }

        System.out.println(sum);
    }
}
