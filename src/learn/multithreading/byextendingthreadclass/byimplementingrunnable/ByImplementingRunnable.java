package learn.multithreading.byextendingthreadclass.byimplementingrunnable;

public class ByImplementingRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Run Method");
    }

    public static void main(String[] args) {
        ByImplementingRunnable b = new ByImplementingRunnable();
//        b.start(); // Runnable class don't have start() method
        b.run(); // It only has run() method
    }
}
