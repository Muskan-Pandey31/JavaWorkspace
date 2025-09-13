package colectionsframework.collections.list;

import java.util.ArrayList;
import java.util.Arrays;

public class ListMethods {
    public static void main(String[] args) {
        ArrayList<String> fruit = new ArrayList<>();

//      Adds element at end

        fruit.add("Apple");
        System.out.println(" At 0th index: "+ fruit);

//      Inserts at specified index

        fruit.add(1, "Banana");
        System.out.println(" At 1st index: " + fruit);

//      Returns element at index

        fruit.get(0);
        System.out.println(" At 0th index: "+ fruit);

//      Replaces element at index

        fruit.set(1, "Orange");
        System.out.println(" Replace at first index: " + fruit);

//      Removes element at index

        fruit.remove(0);
        System.out.println(" After removing 0th index: " + fruit);

//      Removes first occurrence of learn.object

        fruit.remove("Orange");
        System.out.println(" After removing Orange: " + fruit);

        fruit.add("Apple");
        System.out.println(fruit);

//      Returns true if present

        System.out.println(fruit.contains("Apple"));

//      Returns number of elements

        System.out.println(fruit.size());

//      Removes all elements

        fruit.clear();
        System.out.println(" Clear all the elements ");

//      Checks if list is empty

        System.out.println(fruit.isEmpty());


//      Allow multiple null values
        fruit.add(null);
        fruit.add(null);
        fruit.add(null);
        System.out.println(fruit);

//      If we want to add multiple items at a specific index, use addAll() with a collection:-

        fruit.addAll(1, Arrays.asList("Kiwi", "Mango"));
        System.out.println(fruit);
        System.out.println(fruit.get(1));
        fruit.addAll(1, Arrays.asList("Apple", "Banana", "Carrot"));
        System.out.println(fruit);
        System.out.println(fruit.get(1));


        System.out.println((String.valueOf(30)));
        System.out.println(fruit);
        System.out.println(fruit.removeAll(fruit));
        System.out.println(fruit);

    }
}
