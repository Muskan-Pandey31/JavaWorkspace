package colectionsframework.collections.list.linkedlist;

import java.util.LinkedList;

public class LinkedListAsList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Hello");
        System.out.println(list);
        list.add("World");
        System.out.println(list);
        System.out.println(list.get(1));

    }
}
