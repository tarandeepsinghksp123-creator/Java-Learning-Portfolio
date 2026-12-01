package Threads;


public class Threadsynchronization {
    public static void main(String[] args) {
        counter c = new counter() ;
       
        Thread t1= new Thread(c);
        Thread t2 = new Thread(c);
        t1.start();
        t2.start();
        try { 
        t1.join();
        t2.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("final output " +c.count); 
          
    }   
}
class counter implements Runnable {
    int count = 0;
    @Override 
    public void run () {
        for (int i = 0 ; i < 100000 ; i++){
            System.out.println(i);
            increament();
        }

    }
    synchronized void increament(){
        count ++ ;
    }
}
