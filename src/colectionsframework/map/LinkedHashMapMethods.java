package colectionsframework.map;

import java.util.LinkedHashMap;

public class LinkedHashMapMethods {
    public static void main(String[] args) {
        LinkedHashMap<String, String> name = new LinkedHashMap<>();
        name.put("Fruit", "Mango");
        name.put("Colour", "Orange");
        name.put("Animal", "Dog");
        System.out.println(name);

        System.out.println(name.entrySet());
        System.out.println(name.get("Animal"));
        name.put("Animal", "Horse");
        System.out.println(name.get("Animal"));

        name.put("Bird", null);
        System.out.println(name);

        name.put(null, null);
        System.out.println(name);

        name.put(null, "Horse");
        System.out.println(name);


    }

}
