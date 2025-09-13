package colectionsframework.collections.list.linkedlist;

import java.util.LinkedList;

public class LinkedListMethods {
    public static void main(String[] args) {
        LinkedList<String> fruit = new LinkedList<>();
        fruit.add(5, "Apple");
        fruit.addFirst("Orange");
        fruit.addLast("Grapes");
        System.out.println(fruit);
        System.out.println(fruit.get(0));
    }
}
