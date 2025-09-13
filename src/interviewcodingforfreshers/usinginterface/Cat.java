package interviewcodingforfreshers.usinginterface;

public class Cat implements Animal {
    @Override
    public void run() {
        System.out.println("Cat can run");

    }

    static void eat() {
        System.out.println("Cats eat");
    }

    @Override
    public void talk() {
        System.out.println("Meow meow");
    }
}
