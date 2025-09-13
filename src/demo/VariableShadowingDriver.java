package demo;

public class VariableShadowingDriver extends VariableShadowing{
    int a = 11;
    public static void print(){
        VariableShadowingDriver v = new VariableShadowingDriver();
        System.out.println(v.a);
    }

    public static void main(String[] args) {
        VariableShadowingDriver v1 = new VariableShadowingDriver();
        v1.print();
        print();
    }
}
