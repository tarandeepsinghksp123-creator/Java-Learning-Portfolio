package Threads;

public class ThreadPriority {
    public static void main(String[] args) {
        Priority p = new Priority() ;
        Thread t1 = new Thread(p);
        Thread t2 = new Thread(p);
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        
    }
    
}
class Priority implements Runnable {
    @Override 
    public void run () {
        System.out.println(Thread.currentThread().getName() +" Priority = "+Thread.currentThread().getPriority());
    }
}
