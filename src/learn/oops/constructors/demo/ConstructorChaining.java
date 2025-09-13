package learn.oops.constructors.demo;

public class ConstructorChaining {
    int a;
    int b;
    int c;

    ConstructorChaining(){
       this(10, 20); // this() is used for constructor chaining.
        new ConstructorChaining(10, 20); // We can also connect constructor like this.
        System.out.println("This is default constructor");
    }

    ConstructorChaining(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println( a + b + " Two arguments constructor: ");

    }

    public static void main(String[] args) {
        ConstructorChaining c = new ConstructorChaining();

    }
}
