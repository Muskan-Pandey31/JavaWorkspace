package practice.oops.abstraction.secondexample;

public class BirdsApp {
    public static void main(String[] args) {
//        Birds b = new Birds();  // We can't create learn.object for abstract class directly

        Crow crow = new Crow();
        crow.fly();
        crow.eats();
        crow.walks();
    }
}
