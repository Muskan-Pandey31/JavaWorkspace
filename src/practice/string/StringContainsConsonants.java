package practice.string;

public class StringContainsConsonants {
    public static void main(String[] args) {
        System.out.println(stringContainsConsonants("Hello"));
        System.out.println(stringContainsConsonants("Bye"));
    }

    public static boolean stringContainsConsonants(String input) {
        return input.toLowerCase().matches(".*[bcdfghjklmnpqrstvwxyz].*");

    }
}
