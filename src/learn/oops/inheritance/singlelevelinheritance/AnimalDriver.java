package learn.oops.inheritance.singlelevelinheritance;

public class AnimalDriver {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.sleep();

        Animal animal = new Dog();
        animal.eat();
        animal.sleep();

//        Dog myDog = new Animal(); // not allowed, parent cant use child's property
    }
}
