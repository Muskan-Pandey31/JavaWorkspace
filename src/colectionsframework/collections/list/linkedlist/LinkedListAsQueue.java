package colectionsframework.collections.list.linkedlist;

import java.util.LinkedList;

public class LinkedListAsQueue {
    public static void main(String[] args) {
        LinkedList<String> colourQueue = new LinkedList<>();
        colourQueue.offer("Animal"); // Add at end
        System.out.println(colourQueue);
        colourQueue.offer("B");
        System.out.println(colourQueue);
        colourQueue.poll(); // Remove from front
        System.out.println(colourQueue);

    }

}
