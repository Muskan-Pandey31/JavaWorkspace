package javaeight;

@java.lang.FunctionalInterface
public interface FunctionalInterface {
    void func();
    default void getInfo(){
        System.out.println("Print the functionality");

    }

    static void printInfo(){
        System.out.println("Hello World");

    }
}
