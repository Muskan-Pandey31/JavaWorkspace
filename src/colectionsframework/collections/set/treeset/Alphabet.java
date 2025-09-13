package colectionsframework.collections.set.treeset;

import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

public class Alphabet {
    public static void main(String[] args) {
        TreeSet t = new TreeSet();
        TreeSet at = new TreeSet(Collections.singleton(Comparator.class));
        at.add(null);
        System.out.println(at);
        t.add("Animal");
        t.add("B");
        t.add("C");
        System.out.println("Animal".compareTo("B"));
        System.out.println("B".compareTo("C"));
        System.out.println("Animal".compareTo("C"));
        System.out.println("Animal".compareTo("Z"));
        System.out.println("Z".compareTo("Animal"));
        System.out.println("B".compareTo("Animal"));
        System.out.println("C".compareTo("Animal"));
//        Whenever we try add any
//        t.add(null); // It will through runtime exception saying NullPointerException

    }
}
