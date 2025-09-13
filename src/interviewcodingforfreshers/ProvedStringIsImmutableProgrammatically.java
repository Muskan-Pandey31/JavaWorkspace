package interviewcodingforfreshers;

public class ProvedStringIsImmutableProgrammatically {
    public static void main(String[] args) {
        String s = "Hello World!";
        String s1 = s;
        System.out.println(s == s1); // Same reference

    }
}
