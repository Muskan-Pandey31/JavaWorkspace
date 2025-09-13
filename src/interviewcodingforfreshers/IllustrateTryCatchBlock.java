package interviewcodingforfreshers;

public class IllustrateTryCatchBlock {
    public static void main(String[] args) {
        try{
            System.out.println(11 / 0);
        }
        catch (ArithmeticException e){
            System.out.println("Can't divide by 0");
        }
    }
}
