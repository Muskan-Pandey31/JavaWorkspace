package learn.string.stringjoiner;

import java.util.StringJoiner;

public class StringJoinerClass {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner(" ");
        sj.add("Hello");
        sj.add("World");
        sj.add("!");
        System.out.println(sj);

    }
}
