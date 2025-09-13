package practice.oops.interfaces.demo;

public class InterfaceDriver {
    public static void main(String[] args) {

/*      By using class name if we are calling a method and that method returns the same class
        learn.object such type of method is called factory method.  */

        C c = new C();
        c.print();

        A a = new C();
        a.print();

        B b = new C();
        b.print();
    }
}
