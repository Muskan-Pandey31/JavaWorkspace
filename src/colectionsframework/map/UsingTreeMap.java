package colectionsframework.map;

import java.util.TreeMap;

public class UsingTreeMap {
    public static void main(String[] args) {
        TreeMap<String, Integer> num = new TreeMap<>();
        num.put(" One ", 1);
        num.put(" Two ", 2);
        num.put(" Three ", 3);
        System.out.println(num);

        System.out.println(num.get(" Two "));

        TreeMap<Integer, String> fruit = new TreeMap<>();
        fruit.put(1, " Apple ");
        fruit.put(3, " Orange ");
        fruit.put(2, " Banana ");
        fruit.put(5, " Grapes ");
        fruit.put(6, " Mango ");
        fruit.put(4, " Carrot ");

        System.out.println(fruit);

        System.out.println(fruit.get(6));
    }
}
