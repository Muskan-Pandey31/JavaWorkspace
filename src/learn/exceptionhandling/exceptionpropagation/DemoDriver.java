package learn.exceptionhandling.exceptionpropagation;

public class DemoDriver {
    public static void main(String[] args) {
        Demo d = new Demo();
        try{
            d.methodOne();
        }
        catch (ArithmeticException a){
            System.out.println("Can't divided by zero");
        }


    }
}
