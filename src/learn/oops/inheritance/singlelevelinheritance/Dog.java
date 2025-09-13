package learn.oops.inheritance.singlelevelinheritance;

public class Dog extends Animal {

    @Override
    void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    void sleep() {
        System.out.println("Dog is sleeping");
    }
}
