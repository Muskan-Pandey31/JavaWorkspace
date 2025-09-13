package demo;

public class MethodOverriding extends Method {

    public void printInfo(){

        System.out.println(n + n);
    }

    public void printInfo(String s){
        this.s = s;
        System.out.println(s);
    }

    public void printInfo(String s, int n){

        System.out.println(s + " " + n);
    }

    public static void main(String[] args) {
        MethodOverriding m1 = new MethodOverriding();
        m1.printInfo();
        m1.printInfo(" This method got override ");
        m1.printInfo(" Overriding method: ", 31);
    }

}
