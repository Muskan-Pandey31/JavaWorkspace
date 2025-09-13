package learn.oops.methodsignature;

public class MethodSignature {
    public void add(int a, int b, int c){
        System.out.println(" First method called: " + a + b + c);
    }

    public void add(int a, int b, int c, int d){
        System.out.println(" Second method called: " + a + b + c + d);
    }

    public void add(int a, int b, int c, int d, int e){
        System.out.println(" Third method called: " + a + b + c + d + e);
    }
}
