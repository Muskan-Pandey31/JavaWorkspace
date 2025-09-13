package colectionsframework.collections.queue;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueMethods {
    public static void main(String[] args) {
        Queue<Integer> num  = new PriorityQueue<>();
        num.offer(11);
        num.offer(31);
        num.offer(21);
        System.out.println(num);
        System.out.println(num.peek());
        num.poll();
        System.out.println(num);

//      If we want to prioritize the largest value then we have to use customize constructor:-

        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.offer(11);
        pq.offer(31);
        pq.offer(21);

        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq);;

    }
}
