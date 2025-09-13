package colectionsframework.map;

import java.util.HashMap;
import java.util.Map;

public class UsingHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> student = new HashMap<>();
        student.put(1, "Anjana");
        student.put(2, "Gayatri");
        System.out.println(student);
        student.putAll(student);
        System.out.println(student);

        student.put(null, null);
        System.out.println(student);

        student.put(8, null);
        System.out.println(student);

        for (Map.Entry<Integer, String> e : student.entrySet()) {
            System.out.println(e);

            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        for (Integer key : student.keySet()){
            System.out.println(key);

        }

        for (String value : student.values()){
            System.out.println(value);

        }

        System.out.println(student.isEmpty());
        System.out.println(student);

        student.clear();
        System.out.println(student);

        System.out.println(student.isEmpty());

    }
}
