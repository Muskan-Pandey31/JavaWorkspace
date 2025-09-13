package learn.multithreading;

public class InterruptMethod extends Thread {
    @Override
    public void run() {
        System.out.println("Hello");
        try {
            for (int i = 0; i < 6; i++) {
                System.out.println(" I'm lazy Thread: " + i);
                Thread.sleep(3000);
            }

        }
        catch (InterruptedException e){
            System.out.println("I got interrupted");

        }
    }

    public static void main(String[] args) throws InterruptedException {
        InterruptMethod im = new InterruptMethod();
        im.start();
        im.interrupt();
        System.out.println("end of main thread");
    }
}
