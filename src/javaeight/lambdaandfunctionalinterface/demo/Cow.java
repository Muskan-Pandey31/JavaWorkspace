package javaeight.lambdaandfunctionalinterface.demo;

public class Cow implements Animal{
    public static void main(String[] args) {
        Animal a = ()-> System.out.println("Cow is running");
        a.run();
    }

    @Override
    public void run() {
        
    }
}
