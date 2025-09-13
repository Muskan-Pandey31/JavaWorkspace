package learn.variables.localvariables;

public class FinalLocalVariables {
    public static void main(String[] args) {
        final int x = 10;
//        x = 11; // We can't change the value of a final variable.
        System.out.println(x); // java: cannot assign a value to final variable x
    }
}
