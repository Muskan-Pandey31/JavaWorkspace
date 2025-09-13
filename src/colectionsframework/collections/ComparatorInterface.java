package colectionsframework.collections;

import java.util.TreeSet;

import static java.lang.Integer.compare;

public class ComparatorInterface {
    public static void main(String[] args) {
        TreeSet t = new TreeSet(new MyComparator());
        t.add(10);
        t.add(0);
        t.add(15);
        t.add(5);
        compare(5,10);
        compare(5,0);
        t.add(20);
        t.add(20);
        System.out.println(t);
    }


}
