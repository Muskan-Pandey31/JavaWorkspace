package javaeight.lambdaandfunctionalinterface.predicate;

import java.util.function.Predicate;

public class PredicateJoining {
    public static void main(String[] args) {
        Predicate<Integer> p = num -> num > 11;
        System.out.println(p.test(12));



    }
}
