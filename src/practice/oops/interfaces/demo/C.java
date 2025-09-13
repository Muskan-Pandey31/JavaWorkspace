package practice.oops.interfaces.demo;


/* If we want to perform implementation and extend for same class then we have to perform "extends" first,
   after that we can perform "implement".
   If we try to perform "implement" first then we'll get compile time error.
 */
public class C extends D implements A, B {

    @Override
    public void print() {
        System.out.println("printing C");
    }
}
