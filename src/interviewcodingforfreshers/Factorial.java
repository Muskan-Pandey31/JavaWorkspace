package interviewcodingforfreshers;

public class Factorial {
    public static void main(String[] args) {
        int a = 6;
        int fact = 1;
        for (int i = 1; i <= a; i++) {
            fact *= i;
        }

        System.out.println(fact);

    }
}
