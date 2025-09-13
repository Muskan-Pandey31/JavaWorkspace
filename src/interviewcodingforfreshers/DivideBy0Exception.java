package interviewcodingforfreshers;

public class DivideBy0Exception {
    public static void main(String[] args) {

        try{
            int x = 11;
            int y = 0;
            System.out.println(x / y);
        } catch (ArithmeticException e){
            System.out.println(" Can't divided by zero: " + e);
        }

        System.out.println(" Program completed" );
    }
}
