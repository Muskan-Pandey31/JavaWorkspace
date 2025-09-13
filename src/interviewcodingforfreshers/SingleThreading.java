package interviewcodingforfreshers;

public class SingleThreading extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <= 6; i++){
            System.out.println("Child thread is running");
        }
    }

    public static void main(String[] args) {
        SingleThreading s = new SingleThreading();
        s.start();
        for (int i = 0; i <= 6; i++){
            System.out.println("Main thread is running");
            try{
            Thread.sleep(3000);
        }
            catch (Exception e) {

            }

        }
    }
}
