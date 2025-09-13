package colectionsframework.map;

import java.util.HashMap;
import java.util.Map;

public class MapMethods {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Student", 31);
        System.out.println(map);
        map.put("Muskan", 1);
        System.out.println(map);
        map.put("Animal", 6);
        System.out.println(map);

        System.out.println(map.putIfAbsent("Animal", 6));
        System.out.println(map);

        System.out.println(map.containsKey("Animal"));
        System.out.println(map.remove("Animal"));
        System.out.println(map);

        System.out.println(map.get(0));

        System.out.println(map.isEmpty());
        System.out.println(map.size());

        System.out.println(map.keySet());
        System.out.println(map.containsValue(5));
        map.clear();
        System.out.println(map);

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e);

            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
}
