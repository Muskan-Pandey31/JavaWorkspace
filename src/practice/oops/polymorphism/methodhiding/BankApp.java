package practice.oops.polymorphism.methodhiding;

public class BankApp {
    public static void main(String[] args) {
        RBI rbi = new RBI();
        Bank b = new Bank();
        rbi.showInfo();
//        b.showInfo();
    }
}
