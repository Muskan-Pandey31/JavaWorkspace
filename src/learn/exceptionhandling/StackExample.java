package learn.exceptionhandling;

public class StackExample {
    public static void main(String[] args) {
        methodA();
    }

    static void methodA(){
        methodB();
    }

    static void methodB(){
        System.out.println("Inside methodB");
    }
}
