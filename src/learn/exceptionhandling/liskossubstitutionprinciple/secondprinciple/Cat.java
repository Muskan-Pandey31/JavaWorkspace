package learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple;

import learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple.Animal;

import java.io.FileNotFoundException;


/*   ❌ Not Allowed:
        The child method cannot throw a broader or new unrelated checked exception than the one declared in the parent method.

 */
public class Cat extends Animal {

/*    public void makeSound() throws SQLException { // SQLException would be ❌ illegal
       System.out.println("Cats say meow meow");

       }

 */


}
