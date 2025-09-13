package learn.exceptionhandling.exceptionpropagation;

public class Demo {
    public void methodOne(){
        System.out.println("Inside methodOne");
//        try {
            methodTwo();
//        }catch (ArithmeticException a){
//            System.out.println("Can't divided by zero");
//        }
    }
    public void methodTwo(){
        System.out.println("Inside methodTwo");

        System.out.println(10 / 0);

    }
}
