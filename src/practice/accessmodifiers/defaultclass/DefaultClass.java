package practice.accessmodifiers.defaultclass;

class Test {

    public void methodOne(){
        System.out.println("test class methodOne is executed");
    }
}

public class DefaultClass {
    public static void main(String[] args) {

        A1 a = new A1();
        a.methodOne();

    }
}
