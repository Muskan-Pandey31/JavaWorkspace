package interviewcodingforfreshers;

import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder s1 = new StringBuilder(s);
         s1 = s1.reverse();

         String s2 = s1.toString();

        if (s.equals(s2)){
            System.out.println("String is palindrome");

        } else {
            System.out.println("String is not palindrome");

        }
    }
}
