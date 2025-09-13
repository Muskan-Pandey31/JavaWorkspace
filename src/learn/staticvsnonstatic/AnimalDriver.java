package learn.staticvsnonstatic;

public class AnimalDriver {
    public static void main(String[] args) {

//  To call static method we need to write the class name followed by the name of the method

        Animal.walk();

//  We can't access a non-static member from static member
//        Animal.eat();


//  To call  non-static we need to create learn.object of the class

        Animal a = new Animal();
        a.eat();

//  We can access static members from non - static members also

        a.walk();


    }
}
