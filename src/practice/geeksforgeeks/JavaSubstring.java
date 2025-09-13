package practice.geeksforgeeks;

public class JavaSubstring {

    static String javaSub(String S, int L, int R) {
        String substring = S.substring(L, R);
        System.out.println(substring);
        return substring;
    }

    public static void main(String[] args) {
        javaSub("cdbkdub", 0, 6);


    }
}
