package learn.multithreading;

public class YieldMethod extends Thread{
    public void run(){
        for(int i = 0; i < 5; i++){
            Thread.yield();
            System.out.println("Child Thread");
        }
    }

    public static void main(String[] args) {
        YieldMethod ym = new YieldMethod();
        ym.start();
//        Thread.yield();
        for (int i = 0; i < 5; i++){
            System.out.println("Main Method");
        }
    }
}
