package learn.string.string.stringmethods;

public class CharacterAtLastIndex {
    public static void main(String[] args) {
        String s = "Hello World";

     /* Returns the index within the string of the last occurrence of the specified string.
        If String s is not present in input string then -1 is returned as the default value. */

        System.out.println(s.lastIndexOf('r'));
        System.out.println(s.lastIndexOf('H'));
        String s1 = "Hiii";
        System.out.println(s1.lastIndexOf('i'));


    }
}
