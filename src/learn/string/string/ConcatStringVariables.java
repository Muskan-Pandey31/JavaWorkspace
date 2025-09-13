package learn.string.string;

public class ConcatStringVariables {
    public static void main(String[] args) {
        String s = "Hello";
        s.concat("Java");
//      Here, Hello is not changed but a new learn.object is created with “Hello Java”. That is why a string is known as immutable.
        System.out.println(s); /* As we can see in the given figure that two objects are created but s reference variable still
        refers to "Hello" and not to "Hello Java". */

        String s1 = s.concat("Java");
        System.out.println(s1); /* But if we explicitly assign it to the reference variable,
        it will refer to the "Hello Java" learn.object. */
    }
}
