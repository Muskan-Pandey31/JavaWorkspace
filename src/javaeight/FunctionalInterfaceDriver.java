package javaeight;


public class FunctionalInterfaceDriver implements FunctionalInterface{

    public void func() {
        System.out.println("Hello World");

    }

    @Override
    public void getInfo() {
        FunctionalInterface.super.getInfo();
    }

    public static void printInfo(){

    }

    public static void main(String[] args) {
        FunctionalInterfaceDriver f = new FunctionalInterfaceDriver();
        f.func();
        f.getInfo();
        f.printInfo();
    }


}
