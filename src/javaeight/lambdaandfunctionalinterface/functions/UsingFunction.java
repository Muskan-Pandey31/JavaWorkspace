package javaeight.lambdaandfunctionalinterface.functions;

import java.util.function.Function;

public class UsingFunction {
    public static void main(String[] args) {
        Function<String, Integer> f = s -> s.length();
        System.out.println(f.apply("Muskan"));
        System.out.println(f.apply("Hello World!"));


    }


}
