package colectionsframework.collections.list;

import java.util.Vector;

public class UsingClassVector {
    public static void main(String[] args) {
        Vector<String> name = new Vector<>();
        name.add("Muskan");
        System.out.println(name);
        System.out.println(name.get(0));


        Vector<Integer> vector = new Vector<>(10, 5);
        System.out.println("Initial capacity: " + vector.capacity()); // 10

        // Adding 15 elements

        for (int i = 0; i <= 15; i++){
            vector.add(i);
            System.out.println("Added: " + i + ", Size: " + vector.size() + ", Capacity: " + vector.capacity());
        }
    }
}
