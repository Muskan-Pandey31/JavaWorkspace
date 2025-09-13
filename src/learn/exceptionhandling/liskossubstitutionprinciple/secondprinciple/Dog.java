package learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple;

import learn.exceptionhandling.liskossubstitutionprinciple.secondprinciple.Animal;

import java.io.FileNotFoundException;

public class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dogs bark");
    }
}
