package learn.oops.inheritance;

class Child extends Parent{

}
public class DemoDriver {
    public static void main(String[] args) {
        Child c = new Child();
        c.id = 1;
        c.name = " Muskan ";
        c.rollNo = 39;

        c.printDetails();
    }
}
