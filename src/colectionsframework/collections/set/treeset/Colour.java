package colectionsframework.collections.set.treeset;

import java.util.TreeSet;

public class Colour {
    public static void main(String[] args) {


//      Creates an Empty TreeSet Object where all Elements will be Inserted According to Default Natural Sorting Order.

        TreeSet<String> colour = new TreeSet<>();

//      System.out.println(colour.add(null)); // Cannot invoke "java.lang.Comparable.compareTo(Object)" because "k1" is null
        colour.add("White");
        System.out.println(colour);

//        TreeSet t = new TreeSet(colour);
//        System.out.println(t.add(null));

        TreeSet language = new TreeSet();
        language.add("C++");
        language.add("Java");
        language.add("Python");

        System.out.println(language);

/*      We can't store heterogeneous elements, and we don't need generic to specify the learn.object type.
        language.add(1);

 */

    }
}
