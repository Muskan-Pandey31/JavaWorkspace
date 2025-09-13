package practice.oops.interfaces.demo;

// We can't implement from one abstract class to another abstract class. it will through error.
// But we can extend from one abstract class to another abstract class.

public interface A extends B{
    void print();
}
