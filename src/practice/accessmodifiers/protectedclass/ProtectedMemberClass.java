package practice.accessmodifiers.protectedclass;

class Parent{
    protected int i = 0;
    protected int y = 11;
    protected void addMethod(){
        System.out.println(i + y);
    }

static class Children extends Parent{

}
}
public class ProtectedMemberClass {
    public static void main(String[] args) {
        Parent p = new Parent();
        Parent.Children c1 = new Parent.Children();
        c1.addMethod();


        p.addMethod();
    }
}
