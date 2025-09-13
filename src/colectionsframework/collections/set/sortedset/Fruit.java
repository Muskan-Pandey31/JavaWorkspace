package colectionsframework.collections.set.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class Fruit {
    public static void main(String[] args) {
        SortedSet fruit = new TreeSet<>();

/*      It doesn't allow null values and throws NullPointerException null element is inserted in it.
        fruit.add(null);

 */

        fruit.add("Apple");
        fruit.add("Carrot");
        fruit.add("Banana");
        System.out.println(fruit);
        System.out.println(" Returns 1st Element of the SortedSet: "+ fruit.first());
        System.out.println(" Returns Last Element of the SortedSet: " + fruit.last());
        System.out.println(" Returns SortedSet whose Elements are < Object: " + fruit.headSet("Apple"));
        System.out.println(" Returns SortedSet whose Elements are < Object: " + fruit.headSet("Banana"));
        System.out.println(" Returns SortedSet whose Elements are < Object: " + fruit.headSet("Carrot"));

        System.out.println("  Returns SortedSet whose Elements are >= obj1 and <obj2: " + fruit.subSet("Apple", "Carrot"));

        System.out.println(" Returns SortedSet whose Elements are >= Object: " + fruit.tailSet("Apple"));
        System.out.println(" Returns SortedSet whose Elements are >= Object: " + fruit.tailSet("Banana"));
        System.out.println(" Returns SortedSet whose Elements are >= Object: " + fruit.tailSet("Carrot"));

        System.out.println(" If we are using Default Natural Sorting Order then we will get: " + fruit.comparator());

    }
}
