package Threads;

public class TwoThreads {
    public static void main(String[] args) {
        Taskone t1 = new Taskone();
        t1.start();

        Tasktwo t2 = new Tasktwo();
        t2.start();

    }

}

class Taskone extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Numbers from 1 to 5 " + i);
        }
    }
}

class Tasktwo extends Thread {
    @Override
    public void run() {
        for (int i = 6; i <= 10; i++) {
            System.out.println("Numbers from 6 to 10 " + i);
        }
    }
}
