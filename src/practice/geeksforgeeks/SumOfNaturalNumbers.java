package practice.geeksforgeeks;

public class SumOfNaturalNumbers {

    public static int seriesSum(int n) {
        // code here
        int sum = 0;
        for(int i = n; i >= 0; i--){
            sum += i;
        }

        System.out.println(sum);

        return sum;
    }
    public static void main(String[] args) {
        seriesSum(11);

    }
}
