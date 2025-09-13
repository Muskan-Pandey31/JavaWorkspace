package learn.oops.inheritance.aggregation;

public class Child {
    private Parent parent;

    Child(Parent parent){
        this.parent = parent; // Child created with Parent

    }

    void parent(){
        System.out.println("Parent is working");
    }

    Child(){

    }
}
