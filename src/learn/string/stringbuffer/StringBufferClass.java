package learn.string.stringbuffer;

public class StringBufferClass {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" " + "Java");
        System.out.println(sb);
        System.out.println(sb.length());
    }
}
