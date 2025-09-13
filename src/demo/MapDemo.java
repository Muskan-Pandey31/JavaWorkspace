package demo;

import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("One");
        list.add("Two");
        list.add("Three");
        list.add("Four");
        list.add("Five");
        list.add("Six");

        System.out.println(list);

        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Carrot");
        set.add("Grapes");
        set.add("Papaya");
        set.add("Kiwi");

        System.out.println(set);

        Map<List<String>, Set<String>> fruit = new HashMap<>();
        fruit.put(list, set);
        System.out.println(fruit);


        for (int i = 0; i <= fruit.size(); i++) {
            System.out.println(fruit.get(i));
        }
        for (var kv : fruit.keySet()) {

        }

        fruit.forEach((k, v) -> {
            System.out.println(k + " " + v);
        });
    }


}
