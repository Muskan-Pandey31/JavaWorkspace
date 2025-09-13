package learn.string.stringbuilder.stringbuildermethods;

public class CapacityMethod {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.capacity()); // The total allocated capacity can be found by the capacity( ) method.
    }
}
