package practice.oops.abstraction.firstexample;

public class Dog extends Animal{
    @Override
    void eats() {
        System.out.println("Dogs eat");
    }

    @Override
    void walks() {
        System.out.println("Walks on four legs");
    }

    void speaks(){
        System.out.println("Dogs bark");
    }
}
