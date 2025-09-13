package colectionsframework.map;

import java.util.TreeMap;

public class UsingSortedMapThroughTreeMap {
    public static void main(String[] args) {
        TreeMap<String, Integer> name = new TreeMap<>();
        name.put("One", 1);
        name.put("Two", 2);
        name.put("Three", 3);
        System.out.println(name);
        System.out.println(name.firstKey());
        System.out.println(name.firstEntry());
        System.out.println(name.lastKey());
        System.out.println(name.lastEntry());
        System.out.println(name.headMap("One"));
        System.out.println(name);
        System.out.println(name.tailMap("Three"));
        System.out.println(name);
        System.out.println(name.subMap("One", "Three"));
        System.out.println(name);
        System.out.println(name.comparator());
        System.out.println(name);
        name.remove("Two");
        System.out.println(name);
        name.remove("One", 1);
        System.out.println(name);
        System.out.println(name.isEmpty());
        System.out.println(name);
        name.clear();
        System.out.println(name);




    }
}
