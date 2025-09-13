package interviewcodingforfreshers.usinginterface;

public interface Animal {
    void run();

    default void talk(){
        System.out.println("Animals talk");
    }

    static void eat() {
        System.out.println("Animals eat");
    }

}
