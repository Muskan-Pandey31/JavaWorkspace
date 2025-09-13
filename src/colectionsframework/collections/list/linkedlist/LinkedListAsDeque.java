package colectionsframework.collections.list.linkedlist;

import java.util.LinkedList;

public class LinkedListAsDeque {
    public static void main(String[] args) {
        LinkedList<String> fruitDeque = new LinkedList<>();
        fruitDeque.addFirst("Apple");
        System.out.println(fruitDeque);
        fruitDeque.addLast("Banana");
        System.out.println(fruitDeque);
        fruitDeque.add("Grapes");
        System.out.println(fruitDeque);
        fruitDeque.remove();
        System.out.println(fruitDeque);
        fruitDeque.removeLast();
        System.out.println(fruitDeque);
        fruitDeque.remove("Banana");
        System.out.println(fruitDeque);
        fruitDeque.add(null);
        System.out.println(fruitDeque);

    }
}
