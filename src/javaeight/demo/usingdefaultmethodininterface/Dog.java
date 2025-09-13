package javaeight.demo.usingdefaultmethodininterface;

public class Dog implements Animal{
    @Override
    public void run() {
        System.out.println("Dogs run");
    }

    @Override
    public void eat() {
        System.out.println("Dogs eat");
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.run();
        d.eat();
    }
}
