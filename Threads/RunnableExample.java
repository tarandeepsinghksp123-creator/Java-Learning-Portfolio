package Threads;

public class RunnableExample {
    public static void main(String[] args) {
        Mytask thread = new Mytask();
        Thread t1 = new Thread(thread);
        t1.start();
        
    }
    
}
class Mytask implements Runnable {
    @Override 
    public void run (){
        System.out.println("Thread using runnable");
    }

}
