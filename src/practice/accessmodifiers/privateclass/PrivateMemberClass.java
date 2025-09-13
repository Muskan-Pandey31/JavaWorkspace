package practice.accessmodifiers.privateclass;

class A{
    private int a = 10;
    private void methodOne(){
        System.out.println(a);
    }


}
public class PrivateMemberClass {
    public static void main(String[] args) {
        A a = new A();
//      a.methodOne(); //java: methodOne() has private access in practice.accessmodifiers.privateclass.Animal
    }
}
