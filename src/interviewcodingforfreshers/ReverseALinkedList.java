package interviewcodingforfreshers;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;


public class ReverseALinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(3);
        list.add(32);
        list.add(21);
        list.add(81);
        list.add(46);
        System.out.println(list);

//        Collections.sort(list);
//        System.out.println(list);

        Collections.reverse(list);
        System.out.println(list);

    }
}
