package interviewcodingforfreshers;

import java.util.ArrayList;
import java.util.List;

public class MergeTwoList {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(21);
        list1.add(11);
        list1.add(31);
        list1.add(61);
        list1.add(131);
        list1.add(631);
        System.out.println(" List1: " + list1);

        List<Integer> list2 = new ArrayList<>();
        list2.addAll(list1);
        System.out.println(" List2: " + list2);
    }
}
