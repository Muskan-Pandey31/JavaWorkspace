package colectionsframework.collections.queue.arraydeque;

import java.util.ArrayDeque;

public class ArrayDequeMethods {
    public static void main(String[] args) {
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.offer(71);
        arrayDeque.offerFirst(32);
        arrayDeque.offerLast(21);

        System.out.println(arrayDeque);

        System.out.println(arrayDeque.peek());
        System.out.println(arrayDeque.poll());
        System.out.println(arrayDeque);

        System.out.println(arrayDeque.peek());
        System.out.println(arrayDeque.pollFirst());
        System.out.println(arrayDeque);

        System.out.println(arrayDeque.peek());
        System.out.println(arrayDeque.pollLast());
        System.out.println(arrayDeque);

        System.out.println(arrayDeque.peek());
    }
}
