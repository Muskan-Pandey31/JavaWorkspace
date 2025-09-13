package learn.multithreading;

public class JoinMethod extends Thread{
    @Override
    public void run() {
        System.out.println("Sita Thread");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e){

        }

    }

    public static void main(String[] args) throws InterruptedException {
        JoinMethod jm = new JoinMethod();
        jm.start();
//        jm.join();
        System.out.println("Rama Thread");

    }
}
