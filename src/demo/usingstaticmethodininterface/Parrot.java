package demo.usingstaticmethodininterface;

import demo.Parent;

public class Parrot implements Bird{
    public static void main(String[] args) {

//        Parrot p = new Parrot();
//        p.fly(); // We can't access it child class object

        Bird.fly(); // But we can access it by interface name

    }
}
