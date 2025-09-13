package practice.oops.interfaces.calculator;

public class CalDriver {
    public static void main(String[] args) {
        MySecondCal msc = new MySecondCal();
        msc.add();
        msc.sub();
        msc.mul();
        msc.div();
        msc.remainder();
    }
}
