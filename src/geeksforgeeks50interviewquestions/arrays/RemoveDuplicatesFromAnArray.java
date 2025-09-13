package geeksforgeeks50interviewquestions.arrays;


import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromAnArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 2, 3, 1, 2, 3};

        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);
    }
}
