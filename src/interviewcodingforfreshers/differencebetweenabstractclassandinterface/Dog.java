package interviewcodingforfreshers.differencebetweenabstractclassandinterface;

public interface Dog {
    void eats();

//  1. We can create constructor for abstract class

//    Dog(){
//
//    }

//   2. We can't create public, private and protected methods here

    private void bark(){

    }
    default void talk(){
        System.out.println("Dogs bark");
    }

    public static void drink(){
        System.out.println("Dogs drink");
    }

//  3. We can't create objects for interface
}
