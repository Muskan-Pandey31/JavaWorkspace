package learn.string.stringconstructors;
import java.nio.charset.Charset;
import java.util.Arrays;

public class StringConstructors {
    static byte[] byteArr = {11, 12, 13};
    static StringBuffer sb = new StringBuffer("Hello");
    static StringBuilder sb1 = new StringBuilder();

    public static void main(String[] args) {
        String s = new String(byteArr);
        System.out.println();
        System.out.println(Arrays.toString(byteArr));

    }
}
