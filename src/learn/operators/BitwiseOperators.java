package learn.operators;

public class BitwiseOperators {
    public static void main(String[] args) {
        System.out.println(4 & 5);
        System.out.println(4 | 5);
        System.out.println(4 ^ 5);

//        ****** Bitwise complement operator ******
//        System.out.println(~ true); // java: bad operand type boolean for unary operator '~'
        System.out.println(~4);
        System.out.println(~5);
        System.out.println(~10);

    }
}
