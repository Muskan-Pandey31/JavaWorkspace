package learn.string.stringbuffer.stringbuffermethods;

public class CapacityMethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello World");
        System.out.println(sb.capacity()); // The total allocated capacity can be found by the capacity( ) method.
    }
}
