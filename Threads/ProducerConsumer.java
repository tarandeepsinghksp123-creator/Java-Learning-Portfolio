package Threads;

class Sharedresource {
    int data;
    boolean hasdata;

    synchronized void produce(int value) {
        while (hasdata) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        data = value;
        hasdata = true;
        System.out.println("Produced " + data);
        notifyAll();

    }

    synchronized void consume() {
        while (!hasdata) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("consumed " + data);
        hasdata = false;
        notifyAll();
    }

}

public class ProducerConsumer {
    public static void main(String[] args) {
        Sharedresource obj = new Sharedresource();
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                obj.produce(i);
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                obj.consume();
            }
        });

        producer.start();
        consumer.start();

    }

}
