package colectionsframework.collections.set.hashset;

import java.util.Arrays;
import java.util.HashSet;

public class Animal {
    public static void main(String[] args) {
        HashSet<String> animalNames = new HashSet<>();

        animalNames.add("Dog");
        animalNames.add("Cow");
        animalNames.add("Buffalo");
        animalNames.addAll(Arrays.asList("Deer", "Fox", "Goat", "Lion", "Tiger", "Cat"));
        System.out.println(animalNames);

        System.out.println(animalNames.add("Dog"));
        System.out.println(animalNames);
        System.out.println(animalNames.getClass());

    }
}

