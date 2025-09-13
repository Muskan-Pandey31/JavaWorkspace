package practice.geeksforgeeks.string;

public class MultiplyTwoStrings {
    public String multiplyStrings(String s1, String s2) {
        // code here.

        int num = Integer.parseInt(s1);
        int num1 = Integer.parseInt(s2);
        int num2 = num * num1;

        String s = String.valueOf(num2);
        System.out.println(s);
        return s;
    }

    public static void main(String[] args) {
        MultiplyTwoStrings mts = new MultiplyTwoStrings();
//        mts.multiplyStrings(0033, 2);

    }
}
