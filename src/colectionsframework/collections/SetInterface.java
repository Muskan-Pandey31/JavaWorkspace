package colectionsframework.collections;

import java.util.HashSet;
import java.util.Set;

public class SetInterface {
    public static void main(String[] args) {
        Set<String> name1 = new HashSet<>();
        name1.add("Hello");
        name1.add("World!");
        name1.add("World!");
        System.out.println(name1);
    }
}
