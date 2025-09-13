package learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple;

import learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple.Cat;
import learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple.Dog;

import java.io.FileNotFoundException;

public class LSPDriver {
    public static void main(String[] args)  {

        Dog d = new Dog();
        d.makeSound(); // Dogs bark

//      java: unreported exception java.io.FileNotFoundException; must be caught or declared to be thrown

        Cat c = new Cat();
//        c.makeSound();
    }
}
