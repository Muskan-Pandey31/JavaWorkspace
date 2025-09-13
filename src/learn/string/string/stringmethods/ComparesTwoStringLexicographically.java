package learn.string.string.stringmethods;

public class ComparesTwoStringLexicographically {
    public static void main(String[] args) {
        String s = "ABCDE";
        String s1 = "AABCDE";

        /* Compares two string lexicographically, ignoring case considerations.
           Note: In this case, it will not consider case of a letter (it will ignore whether it is uppercase or lowercase). */

        System.out.println(s.compareTo(s1));
    }
}
