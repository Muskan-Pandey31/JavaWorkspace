package learn.object.clonemethod;

public class NonCloneable {
    int a = 11;
    int b = 31;

    public static void main(String[] args) throws CloneNotSupportedException {
        NonCloneable nc = new NonCloneable();
        NonCloneable nc1 = (NonCloneable) nc.clone();
        nc1.a = 61;
        nc1.b = 21;

//      We didn't implement cloneable interface so, we'll get runtime exception saying CloneNotSupportedException.

        System.out.println(" nc.a: " + nc.a + "*****" + " nc.b: " + nc.b);
        System.out.println(" nc1.a: " + nc1.a + "*****" + " nc1.b: " + nc1.b);


    }
}
