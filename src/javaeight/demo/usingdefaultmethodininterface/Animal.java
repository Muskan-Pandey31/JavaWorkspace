package javaeight.demo.usingdefaultmethodininterface;

public interface Animal {
    void run();
    default void eat(){
        System.out.println("Animals eat");
    }

    static void talk(){
        System.out.println("Animals talk");
    }

    public static void main(String[] args) {
        Animal a = new Animal() {
            @Override
            public void run() {

                System.out.println("Animal is running");
            }
        };

        a.run();
        a.eat();
        talk();
    }
}
