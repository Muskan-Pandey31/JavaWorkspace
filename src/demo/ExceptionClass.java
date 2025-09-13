package demo;

public class ExceptionClass {
    public static void main(String[] args) throws Exception{

        try{
            System.out.println(10 / 0);
        }
        catch (ArithmeticException a){
            System.out.println("Can't divide by zero");
        }
    }
}
