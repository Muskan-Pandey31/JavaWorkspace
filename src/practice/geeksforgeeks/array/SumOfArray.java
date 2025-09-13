package practice.geeksforgeeks.array;

public class SumOfArray {

    int arraySum(int arr[]) {
        // code here

        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        System.out.println(total);

        return total;



    }
    public static void main(String[] args) {
        SumOfArray sa = new SumOfArray();
        sa.arraySum(new int[]{1,2,3,4,5,6});

    }
}
