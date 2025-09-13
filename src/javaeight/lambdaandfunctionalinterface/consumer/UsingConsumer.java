package javaeight.lambdaandfunctionalinterface.consumer;

import java.util.function.Consumer;

public class UsingConsumer {
    public static void main(String[] args) {
        Consumer<String> c = (a) -> System.out.println(a);
        c.accept("Hello World");
    }
}
