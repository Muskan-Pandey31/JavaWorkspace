package learn.string.stringbuffer.stringbuffermethods;

public class EnsureCapacityMethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.ensureCapacity(61); // Ensures capacity is at least equal to the given minimum.
        System.out.println(sb.capacity());
    }
}
