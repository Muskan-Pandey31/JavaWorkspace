package learn.oops.methodsignature;

public class MethodSignatureDriver {
    public static void main(String[] args) {
        MethodSignature ms = new MethodSignature();
        ms.add(1,2,3,4,5);
        ms.add(1,2,3);
        ms.add(1, 2, 3, 4);
    }
}
