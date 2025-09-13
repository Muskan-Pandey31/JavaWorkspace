package learn.string.string.stringmethods;

public class ConvertStringToArray {
    public static void main(String[] args) {
        String s = "Hello World";
        System.out.println(s.toCharArray()); // Converts this String to a new character array.
        char[] ch = s.toCharArray();
        System.out.println(ch);
    }
}
