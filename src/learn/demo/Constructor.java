package learn.demo;

public class Constructor {
    int a;
    Constructor(){

    }
    Constructor(int a){
        System.out.println("One argument constructor" + a);
    }
    Constructor(int a, int b){
        System.out.println("Two argument constructor");
    }
    Constructor(int a, int b, int c){
        System.out.println("Three argument constructor");
    }
    Constructor(int a, int b, int c, int d ){
        System.out.println("Four argument constructor");

    }
    Constructor(int a, int b, int c, int d, int e){
        System.out.println("Five argument constructor");
    }

    {
        System.out.println("Inside non-static");
    }
    static {
        System.out.println("Inside static block");
    }
    void nonstatic(){
        System.out.println("Inside non-static ()");
    }
    static void staticMethod(){
        System.out.println("static method");
    }

    public static void main(String[] args) {
        staticMethod();
        System.out.println("inside main method");
        staticMethod();
        Constructor c = new Constructor();
        c.nonstatic();
        Constructor.staticMethod();
        Constructor c3 = new Constructor(11, 31, 21);
        Constructor c5 = new Constructor(1, 2, 3, 4, 5);
        Constructor c1 = new Constructor(5);
        Constructor c2 = new Constructor(21, 41);
        Constructor c4 = new Constructor(1, 2, 3, 4);




    }
}

