package practice.oops.interfaces.calculator;

public class MyCal implements Cal, SecondCal {
    @Override
    public void add() {
        int a = 11;
        int b = 31;
        System.out.println(a + b);
    }

    @Override
    public void sub() {
        int a = 11;
        int b = 31;
        System.out.println(a - b);
    }

    @Override
    public void mul() {
        int a = 11;
        int b = 31;
        System.out.println(a * b);
    }

    @Override
    public void div() {
        int a = 11;
        int b = 31;
        System.out.println(a / b);
    }

    @Override
    public void remainder() {
        int a = 11;
        int b = 31;
        System.out.println(a % b);
    }
}
