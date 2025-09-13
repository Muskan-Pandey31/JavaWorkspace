package learn.exceptionhandling.customexception;

public class UncheckedException extends RuntimeException{
    public UncheckedException(String message) {
        super(message);
    }
}
