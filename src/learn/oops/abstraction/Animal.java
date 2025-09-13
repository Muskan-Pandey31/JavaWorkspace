package learn.oops.abstraction;

abstract class Animal {
    Animal(){
        System.out.println("Parent Class");
    }
    abstract void walk();
    public void eat(){
        System.out.println("Animal eats");
    }
}
