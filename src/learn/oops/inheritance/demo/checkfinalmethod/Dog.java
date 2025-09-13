package learn.oops.inheritance.demo.checkfinalmethod;


public class Dog extends Animal {

/*    Parent class final methods we can't override in the Child class.

    public void eat(){
        System.out.println("Dogs eat");
    }

    java: eat() in learn.oops.inheritance.demo.checkfinalmethod.Dog cannot override eat()
    in learn.oops.inheritance.demo.checkfinalmethod.Animal
    overridden method is final */


/*    Parent class non - final methods we can override as final in child class.
      We can override native methods in the child classes.
  */
    public final void walk(){
        System.out.println(" Dogs walk ");
    }

}
