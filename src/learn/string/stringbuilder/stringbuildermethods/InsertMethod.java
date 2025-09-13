package learn.string.stringbuilder.stringbuildermethods;

public class InsertMethod {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello Java");
        System.out.println(sb.insert(10, " " + "World")); // Inserts text at the specified index position.
    }
}
