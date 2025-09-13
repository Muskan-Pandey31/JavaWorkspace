package demo.usingstaticmethodinclass;

public class Dog {
    public static void main(String[] args) {
        Dog d = new Dog();
    //    d.eat();
        Animal.eat();

        Demo d1 = new Demo();
        d1.eat();
    }
}
