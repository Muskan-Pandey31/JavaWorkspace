package geeksforgeeks50interviewquestions.string.palindrome;

import java.util.Scanner;

public class PalindromeString {
    public static int palindromeString(String s){
        int startIndex = 0;
        int lastIndex = s.length() - 1;
        while(startIndex <= lastIndex){
            if(s.charAt(startIndex) != s.charAt(lastIndex)) {
                return 0;

            }
                startIndex++;
                lastIndex--;

        }

        return 1;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(palindromeString(s));
    }
}
