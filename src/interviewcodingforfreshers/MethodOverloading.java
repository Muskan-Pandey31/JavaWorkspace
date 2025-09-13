package interviewcodingforfreshers;

public class MethodOverloading {
    String s = "Hello World!";
    public void printInfo(String s){
        this.s = s;
        System.out.println(s);
    }

    public void printInfo(){
        System.out.println("Bpnjour");
    }

    public static void main(String[] args) {
        MethodOverloading m = new MethodOverloading();
        m.printInfo(m.s);
        m.printInfo();
    }
}
