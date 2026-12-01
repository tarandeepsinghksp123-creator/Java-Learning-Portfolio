package Threads;

public class ThreadSleep {
    public static void main(String[] args) {
        NumPrinter num = new NumPrinter();
        Thread t1 = new Thread(num);
        Thread t2 = new Thread(num);

        t1.setName("worker - 1");
        t2.setName("worker - 2 ");

        t1.start();
        t2.start();

    }

}

class NumPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Numbers from 1 to 5" + i + " " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

        }
    }
}
