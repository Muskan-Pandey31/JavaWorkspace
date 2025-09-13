package practice.geeksforgeeks.string;

public class PalindromeString {
    boolean isPalindrome(String s) {
        // code here


        StringBuilder sb = new StringBuilder(s);
        String reversed = sb.reverse().toString();
        System.out.println(s.equals(reversed));
        return s.equals(reversed);

    }

    public static void main(String[] args) {
        PalindromeString ps = new PalindromeString();
        ps.isPalindrome("abba");


    }
}
