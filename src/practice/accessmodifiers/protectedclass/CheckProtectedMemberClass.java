package practice.accessmodifiers.protectedclass;

class Child extends Parent{

}
public class CheckProtectedMemberClass {
    public static void main(String[] args) {
        Child c = new Child();
        c.addMethod();
    }
}
