package learn.operators;

public class TypeCastOperator {
    public static void main(String[] args) {


//    The type cast operator in Java is used to convert one data type into another manually. This is called type casting.
//    There are two types of it
//    1. Widening Casting (Implicit) — Safe
//    Converts a smaller type to a larger type automatically:

        int x = 11;
        double d = x;
        System.out.println(x);

//        2. Narrowing Casting (Explicit) — Risky
//        Converts a larger type to a smaller type manually using the cast operator:

        long l = 60;
        int n = (int) l;
        System.out.println(n);

        double d1 = 10.6;
        float f = (float) d1;
        System.out.println(f);
        int b = (int) d1;
        System.out.println(b);

        int a = 130;
        byte c = (byte) a;
        System.out.println(c);


     }

}
