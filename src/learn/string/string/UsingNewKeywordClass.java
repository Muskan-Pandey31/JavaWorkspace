package learn.string.string;

public class UsingNewKeywordClass {

    public static void main(String[] args) {
        String s = new String("Hello");
        String s1 = new String("Hello");
        System.out.println(s == s1); // false
        System.out.println(s.equals(s1));

        String s3 = "Hello";
        String s4 = "Hello";
        String s5 = new String("Hello");
        System.out.println((s3 == s5 )+ " "+ (s4 == s5));
        System.out.println(s3 == s4);
    }
}
