package interviewcodingforfreshers;

public class PrimeNumber {
    public static void main(String[] args) {
        int a = 16;
        int count = 0;
        for (int i = 1; i <= a; i++) {
            if (a % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("It's a prime number");

        } else {
            System.out.println("It's not a prime number");
        }

    }

}
