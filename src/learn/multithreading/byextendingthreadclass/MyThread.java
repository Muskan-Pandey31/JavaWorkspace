package learn.multithreading.byextendingthreadclass;

public class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Child Thread" + i);
        }
    }

    public static void main(String[] args) {
        MyThread mt = new MyThread();
        mt.start();
        mt.run();
        for (int i = 0; i < 5; i++) {
            System.out.println("main thread");
        }
        System.out.println("****************************");

    }
}
