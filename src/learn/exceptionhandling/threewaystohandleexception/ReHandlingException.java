package learn.exceptionhandling.threewaystohandleexception;


/* ✅ 2. Re-handling the Exception (a.k.a. Re-throwing):- An exception is caught, and after handling or logging,
         it is thrown again to be handled by the caller. */

import learn.exceptionhandling.threewaystohandleexception.DuckingTheException;

public class ReHandlingException {
    public static void main(String[] args) {
        System.out.println("Inside main");
        DuckingTheException de = new DuckingTheException();

        try {
            de.he1.alpha();
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("Main finally");
        }
    }
}
