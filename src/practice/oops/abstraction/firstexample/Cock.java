package practice.oops.abstraction.firstexample;

public class Cock extends Animal{

    @Override
    void eats() {
        System.out.println("Cock eats");

    }

    @Override
    void walks() {
        System.out.println("Walks on two legs ");
    }

    @Override
    void speaks() {
        System.out.println("COCK-Animal-DOODLE-DOO");
    }
}
