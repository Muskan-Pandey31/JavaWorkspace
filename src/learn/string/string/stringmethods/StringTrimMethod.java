package learn.string.string.stringmethods;

public class StringTrimMethod {
    public static void main(String[] args) {
        String s = " Hey, How r you??? ";
        System.out.println(s);

/*      Returns the copy of the String, by removing whitespaces at both ends.
        It does not affect whitespaces in the middle. */

        System.out.println(s.trim());
        System.out.println(s);

    }
}
