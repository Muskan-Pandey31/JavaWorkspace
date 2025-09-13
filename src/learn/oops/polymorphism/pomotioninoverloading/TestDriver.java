package learn.oops.polymorphism.pomotioninoverloading;

public class TestDriver {
    public static void main(String[] args) {
        Test t = new Test();
        t.printInfo('6');
        t.printInfo(10.5f);
//        t.printInfo(10.5);

        /* java: no suitable method found for printInfo(double)
    method learn.oops.polymorphism.pomotioninoverloading.Test.printInfo(int) is not applicable
      (argument mismatch; possible lossy conversion from double to int)
    method learn.oops.polymorphism.pomotioninoverloading.Test.printInfo(float) is not applicable
      (argument mismatch; possible lossy conversion from double to float) */
    }
}
