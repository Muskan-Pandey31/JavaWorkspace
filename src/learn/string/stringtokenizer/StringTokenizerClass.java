package learn.string.stringtokenizer;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.StringTokenizer;

public class StringTokenizerClass {
    public static void main(String[] args) {
        String s = "Hello,   World";
        System.out.println(s);
        String[] split = s.split("",0);
        System.out.println(Arrays.toString(split));
        StringTokenizer st = new StringTokenizer(s);
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }

//        StringTokenizer s1 = new StringTokenizer("apple,banana,grape", ",");
//        System.out.println(s1);



    }
}
