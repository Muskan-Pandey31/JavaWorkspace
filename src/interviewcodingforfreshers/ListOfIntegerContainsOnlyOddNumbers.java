package interviewcodingforfreshers;

import java.util.ArrayList;
import java.util.List;

public class ListOfIntegerContainsOnlyOddNumbers {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);

        int countEven = 0;

        for (int i : list) {
            if (i % 2 == 0) {
                countEven++;
            }
        }

        if (countEven == 0){
            System.out.println("List contains only odd numbers");

        } else {
            System.out.println("List contains even numbers too");
        }

    }
}
