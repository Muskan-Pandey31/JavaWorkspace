package learn.multithreading.byextendingthreadclass;

public class OverrideStartMethod extends Thread {
    @Override
    public void start() {
        System.out.println("Start Method");
    }

    @Override
    public void run() {
        System.out.println("Run Method");
    }

    public static void main(String[] args) {
        OverrideStartMethod o = new OverrideStartMethod();
        o.start();
        System.out.println("Main Method");
    }
}
