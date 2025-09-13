package learn.string.stringbuffer.stringbuffermethods;

public class AppendCodePointMethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello Java");

//      This method appends the string representation of the codePoint argument to this sequence.

        System.out.println(sb.appendCodePoint(61));
        System.out.println(sb.append("Love"));
        System.out.println(sb);
    }
}
