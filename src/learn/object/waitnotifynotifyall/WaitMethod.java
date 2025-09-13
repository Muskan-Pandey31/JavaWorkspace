package learn.object.waitnotifynotifyall;

public class WaitMethod extends Thread{
    @Override
    public void run() {
        System.out.println("Hello World!");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Hello India");

        }
    }

    public static void main(String[] args) {
        WaitMethod w = new WaitMethod();
        w.start();

    }
}
