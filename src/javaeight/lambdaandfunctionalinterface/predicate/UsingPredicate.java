package javaeight.lambdaandfunctionalinterface.predicate;

import java.util.Scanner;
import java.util.function.Predicate;

public class UsingPredicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Predicate<Integer> p = i -> (i >= 6);
        System.out.println(p.test(6));

        Predicate<Integer> p1 = I -> (I > 10);
        System.out.println(p1.test(20));

        Predicate<String> s = s1 -> s1.length() >= 6;
        System.out.println(s.test(sc.nextLine()));
    }
}
