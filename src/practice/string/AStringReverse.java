package practice.string;

import java.util.Scanner;

public class AStringReverse {
    static String revStr(String s) {
        // code here
        StringBuilder reversed = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed.append(s.charAt(i));
        }
        return reversed.toString();

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(revStr("GeeksforGeeks"));

    }
}
