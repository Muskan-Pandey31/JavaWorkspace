package colectionsframework.collections.set;

import java.util.HashSet;

public class SearchOperationInHashSet {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Java");
        names.add("C++");
        names.add("Python");
        names.add("C");
        names.add("JavaScript");
        names.add(null);

        System.out.println(names.contains("Html")); // Checking through hashcode() method.
        System.out.println(names.contains("C"));
        System.out.println(names);
        System.out.println(names.add(null)); // If the learn.object already exists → add() returns false (doesn't store)
        System.out.println(names.add("CSS")); // If the learn.object doesn't exist → add() returns true (store)
        System.out.println(names);

    }
}
