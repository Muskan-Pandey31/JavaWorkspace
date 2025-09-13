package interviewcodingforfreshers;

import java.util.Arrays;

public class SplitTheStrings {
    public static void main(String[] args) {
        String s = "Hello World";
        String[] s1 = s.split("");
        System.out.println(Arrays.toString(s1));
        String[] s2 = s.split(" ");
        System.out.println(Arrays.toString(s2));
        String[] s3 = s.split(",");
        System.out.println(Arrays.toString(s3));
        String[] s4 = s.split(" , ");
        System.out.println(Arrays.toString(s4));

        for (char ch : s.toCharArray()) {
            System.out.print(ch + " ");
        }

    }

}
