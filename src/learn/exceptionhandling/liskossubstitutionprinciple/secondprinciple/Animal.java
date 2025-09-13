package learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple;

import java.io.IOException;


/*      If a parent class method declares to throw a checked exception, then:

        The overriding child class method:

        Can throw the same exception, or

        Can throw a subclass of that exception (an "is-a" relationship — this is what you're referring to), or

        Can choose not to throw any exception at all.

        This satisfies the LSP,
        because objects of the child class can still be substituted for parent objects without breaking the program.

 */
public class Animal {

    public void makeSound() throws IOException {
        System.out.println("Animal makes sound");

    }
}
