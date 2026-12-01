package Threads;

public class MultipleThreadsRunnable {
    public static void main(String[] args) {
        Numberprinter task = new Numberprinter();
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        t1.setName("Worker 1");
        t2.setName("Worker 2");
        t3.setName("Worker 3");

        t1.start();
        t2.start();
        t3.start();
    }

}

class Numberprinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("number from 1 to 10 " + i);
            System.out.println("Name of the current Thread " + Thread.currentThread().getName());
        }

    }
}
