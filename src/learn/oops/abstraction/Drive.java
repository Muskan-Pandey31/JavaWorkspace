package learn.oops.abstraction;

public class Drive {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.walk();
        h.eat();

        Chicken c = new Chicken();
        c.walk();
        c.eat();
    }
}
