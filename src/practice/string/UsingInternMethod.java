package practice.string;

public class UsingInternMethod {
    public static void main(String[] args) {
        String sb = new String("Hello Java").intern();
        String sb1 = new String("Hello Java").intern();
        System.out.println(sb == sb1);

    }
}
