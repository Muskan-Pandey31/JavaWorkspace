package colectionsframework.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionInterface {
    public static void main(String[] args) {
        Collection<Integer> collection = new ArrayList<>();
        collection.add(21);
        collection.add(31);
        collection.add(85);
        collection.add(11);
        collection.add(43);
        collection.add(31);

        System.out.println(collection);
        System.out.println(" Min element: " + Collections.min(collection));
        System.out.println(" Max element: " + Collections.max(collection));
        System.out.println(" Frequency of 11: " + Collections.frequency(collection,11));



    }
}
