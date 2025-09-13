package practice.accessmodifiers.defaultclass;

class A1 {

    void methodOne(){

        System.out.println("methodOne is executed");
    }
}
public class DefaultMemberClass {
    public static void main(String[] args) {
        A1  a = new A1();
        a.methodOne();
    }
}
