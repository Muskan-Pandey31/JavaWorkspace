package practice.oops.interfaces.birdsexample;

public interface Birds  {
    void fly();


// We can use concrete methods in interface but either it should be static or default.
    static void fly1(){

    }

    default void fly2(){

    }
}
