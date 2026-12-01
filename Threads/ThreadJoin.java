package Threads;

public class ThreadJoin {
    public static void main(String[] args) {
        Task1 task1 = new Task1() ;
        Task2 task2 = new Task2() ;
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start(); 

        try {
            t1.join();
            t2.join();
        } 
        catch (InterruptedException e)
        {
            System.out.println(e);
        } 
        System.out.println("Code is completed");             
    }    
}
class Task1 implements Runnable {
    @Override 
    public void run (){
        for (int i = 1 ; i <= 5 ; i++) {
            System.out.println("Number from 1 to 5" + i + "|" +Thread.currentThread().getName());
        }
    }
}
class Task2 implements Runnable {
    @Override 
    public void run (){
        for (int i = 6 ; i <= 10 ; i++) {
            System.out.println("Number from 6 to 10" + i + "|" +Thread.currentThread().getName());
        }
    }
}
