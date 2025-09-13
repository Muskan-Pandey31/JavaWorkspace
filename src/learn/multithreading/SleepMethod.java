package learn.multithreading;

public class SleepMethod extends Thread {
    @Override
    public void run() {
        System.out.println("Hello World!");
    }

    public static void main(String[] args) throws InterruptedException {
        SleepMethod sm = new SleepMethod();
        sm.start();

//      If a Thread don't want to perform any operation for a particular amount of time then we should go for sleep() method.

        System.out.println("M");
        Thread.sleep(3000);
        System.out.println("E");
        Thread.sleep(3000);
        System.out.println("G");
        Thread.sleep(3000);
        System.out.println("Animal");

    }
}
