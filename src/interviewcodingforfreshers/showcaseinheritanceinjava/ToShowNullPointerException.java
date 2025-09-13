package interviewcodingforfreshers.showcaseinheritanceinjava;

public class ToShowNullPointerException {
    public static void main(String[] args) {
        String s = null;
        System.out.println(s.length()); // Exception in thread "main" java.lang.NullPointerException
    }
}
