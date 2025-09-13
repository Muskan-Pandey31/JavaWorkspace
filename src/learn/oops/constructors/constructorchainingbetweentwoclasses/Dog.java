package learn.oops.constructors.constructorchainingbetweentwoclasses;


public class Dog extends Animal {
    Dog(String s){
        super();
        System.out.println("Child class constructor" + s);
    }
}
