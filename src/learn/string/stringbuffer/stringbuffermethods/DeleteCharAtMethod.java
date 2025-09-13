package learn.string.stringbuffer.stringbuffermethods;

public class DeleteCharAtMethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Good Morning India");
        System.out.println(sb.deleteCharAt(0)); // Deletes the character at the index specified by the loc.
    }
}
