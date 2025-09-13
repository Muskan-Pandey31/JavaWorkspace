package interviewcodingforfreshers.differencebetweenabstractclassandinterface;

public class Driver extends Cow implements Dog {
    @Override
    void eat() {
        System.out.println("Cows eat");

    }

    @Override
    public void eats() {
        System.out.println("Dogs eat");
    }


    public static void main(String[] args) {
        Driver d = new Driver();
        d.eat();

        Cow c = new Cow() {
            @Override
            void eat() {

            }
        };

        Dog d1 = new Dog() {
            @Override
            public void eats() {

            }
        };

    }
}
