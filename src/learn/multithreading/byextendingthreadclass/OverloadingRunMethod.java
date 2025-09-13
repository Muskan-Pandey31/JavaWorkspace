package learn.multithreading.byextendingthreadclass;

public class OverloadingRunMethod extends Thread {
    @Override
    public void run() {
        System.out.println("No arg method");
    }

    public void run(int i){
        System.out.println("int arg method");
    }

    public static void main(String[] args) {
        OverloadingRunMethod olr = new OverloadingRunMethod();
        olr.start();

    }
}
