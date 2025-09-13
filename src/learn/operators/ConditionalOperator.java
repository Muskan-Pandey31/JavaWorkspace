package learn.operators;

public class ConditionalOperator {
    public static void main(String[] args) {

//      If condition is true → expression1 is executed.

        int x = (10 > 20) ? 30 : 40;
        System.out.println(x);

//      If condition is false → expression2 is executed.

        int y = (10 < 20) ? 30 : 40;
        System.out.println(y);

//      Nesting of conditional operator is possible.

        int z = (10 > 20) ? 30 : ((100 > 20) ? 40 : 50);
        System.out.println(z);

    }
}
