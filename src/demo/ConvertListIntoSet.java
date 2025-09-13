package demo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConvertListIntoSet {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(12);
        list.add(15);
        list.add(10);
        list.add(12);
        list.add(15);
        list.add(10);
        list.add(12);
        list.add(15);

        System.out.println(list);

        Set<Integer> set = new HashSet<>();
        set.addAll(list);
        System.out.println(set);
    }
}
