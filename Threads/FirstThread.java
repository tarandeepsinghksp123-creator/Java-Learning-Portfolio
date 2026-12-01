package Threads;

class Mythread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class FirstThread {
    public static void main(String[] args) {
       Mythread T = new Mythread();
        T.start();
        System.out.println("code is running");
        System.out.println("name = " +Thread.currentThread().getName());

    }

}
