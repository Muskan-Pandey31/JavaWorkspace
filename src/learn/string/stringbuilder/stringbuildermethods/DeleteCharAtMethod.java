package learn.string.stringbuilder.stringbuildermethods;

public class DeleteCharAtMethod {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Good Morning India");
        System.out.println(sb.deleteCharAt(0)); // Deletes the character at the index specified by the loc.
    }
}
