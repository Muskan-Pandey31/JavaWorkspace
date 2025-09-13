package learn.importlibrary;
import static java.lang.Integer.MAX_VALUE;
import static java.lang.Byte.*;
public class PrecedenceOfStaticMembers {
    static int MAX_VALUE = 999;
    public static void main(String[] args) {
        System.out.println(MAX_VALUE);

    }
}
