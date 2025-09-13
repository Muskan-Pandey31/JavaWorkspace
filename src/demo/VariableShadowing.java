package demo;

public class VariableShadowing {
    int a = 10;

    public static void print(){
        VariableShadowing v = new VariableShadowingDriver();
        System.out.println(v.a);
    }
}
