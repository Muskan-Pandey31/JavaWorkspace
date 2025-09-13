package geeksforgeeks50interviewquestions.string.palindrome;

import java.util.Scanner;

public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(s);
        StringBuffer s1 = new StringBuffer(s);
        s1.reverse();
        System.out.println(s1);
        String s2 = String.valueOf(s1);

        if (s.equals(s2)) {

            System.out.println("It's palindrome");

        } else {

            System.out.println("It's not palindrome");

        }
    }
}
