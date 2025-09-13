package demo;

public class Method {
    String s;
    int n;
    public void printInfo(){
        System.out.println("Hello World");
    }

    public void printInfo(String s){
       this.s = s;
        System.out.println("Namaste");
        System.out.println(s);
    }

    public void printInfo(String s, int n){
        this.s = s;
        this.n = n;
        System.out.println("Bonjour");
        System.out.println(s);
        System.out.println(n);
    }

    public static void main(String[] args) {
        Method m = new Method();
        m.printInfo();
        m.printInfo("Hello");
        m.printInfo("Hey", 11);
    }
}
