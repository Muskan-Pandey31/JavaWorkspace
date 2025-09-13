package geeksforgeeks50interviewquestions.string;

import java.util.Scanner;

public class ReverseAString {
    public static String reverseAString(String s){
        StringBuffer s1 = new StringBuffer();
        for (int i = s.length() - 1; i >= 0; i--){
            s1.append(s.charAt(i));

        }

        return s1.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reverseAString(s));
    }
}
