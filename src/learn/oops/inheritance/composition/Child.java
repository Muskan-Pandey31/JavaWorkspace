package learn.oops.inheritance.composition;

//import learn.oops.inheritance.composition.Parent;
public class Child {
    private Parent parent; // Composition (Child owns Parent)


    Child(){
        this.parent = new Parent(); // Child created with Parent

    }

    void parent(){
        System.out.println("Parent is working");
    }
}
