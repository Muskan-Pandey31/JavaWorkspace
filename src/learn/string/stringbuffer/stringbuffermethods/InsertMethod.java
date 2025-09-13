package learn.string.stringbuffer.stringbuffermethods;

public class InsertMethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello Java");
        System.out.println(sb.insert(10, " " + "World")); // Inserts text at the specified index position.
    }
}
