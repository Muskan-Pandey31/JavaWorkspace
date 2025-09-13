package practice.oops.abstraction.secondexample;

public class Crow extends Birds {
    @Override
    void eats() {
        System.out.println("Crows eat");
    }

    @Override
    void fly() {
        System.out.println("Crows can fly");

    }

    @Override
    public void walks() {
        super.walks();
    }
}
