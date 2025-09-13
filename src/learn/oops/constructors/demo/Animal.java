package learn.oops.constructors.demo;

public class Animal {
    String animal;

//  Constructor chaining is nothing but a process where a constructor calling another constructor.
    Animal(){
        this("Dog");
        System.out.println("Default constructor is calling parameterized constructor");
    }

    Animal(String animal){
        this.animal = animal;
        System.out.println(animal);
    }

    public static void main(String[] args) {
        Animal a = new Animal();
    }
}
