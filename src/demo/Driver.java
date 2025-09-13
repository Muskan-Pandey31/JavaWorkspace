package demo;

public class Driver {
    public static void main(String[] args) {
/*  Parent class reference can be hold child class learn.object but by using that reference we can call only methods available
    in parent class and child specific methods we can't call  */
        Parent p = new Child();
        p.showInfo();

//        p.printInfo();


//  If we want to access child class then we have to make child class's learn.object

        Child c = new Child();
        c.printInfo();
        c.showInfo();


        String s1 = "Hello";
        String s = new String("Hello").intern();
        System.out.println(s == s1);

        System.out.println(s.compareTo(s1));


    }
}
