package javaeight.lambdaandfunctionalinterface.supplier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class UsingSupplier {
    public static void main(String[] args) {
        Supplier<String> s = () -> "Hello World";
        System.out.println(s.get());

        Supplier<Integer> n = () -> 6;
        System.out.println(n.get());

//        Map<Integer, Integer> map = new HashMap<>();
//        map.put(1,1);
//        System.out.println(map);
    }

}
