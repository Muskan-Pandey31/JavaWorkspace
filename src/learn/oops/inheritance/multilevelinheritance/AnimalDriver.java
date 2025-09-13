package learn.oops.inheritance.multilevelinheritance;

public class AnimalDriver {
    public static void main(String[] args) {
        Animal animalOnly = new Animal();
        animalOnly.eat();
        Animal animal = new Dog();
        animal.eat();
        Dog dog = new Dog();
        dog.eat();
        Animal pug = new Pug();
        pug.eat();

    }
}
