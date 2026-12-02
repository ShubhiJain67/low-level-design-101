package concurrency.coordination;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class Backpressure {
    private static final int QUEUE_SIZE = 2;
    private static final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(QUEUE_SIZE);

    // Endlessly waits for the queue to get empty
    public static void blockProducer(int num) throws InterruptedException {
        queue.put(num);
    }

    // Waits for the queue to get empty for a specific duration of time
    public static void timedoutProducer(int num) throws InterruptedException {
        boolean accept = queue.offer(num, 100, TimeUnit.MILLISECONDS);
        if (accept) {
            System.err.println("Message was accepted by the queue");
        } else {
            System.err.println("Message was rejected by the queue");
        }
    }

    // Will simply reject all the messages if the queue is full
    public static void rejectProducer(int num) throws InterruptedException {
        boolean accept = queue.offer(num);
        if (accept) {
            System.err.println("Message was accepted by the queue");
        } else {
            System.err.println("Message was rejected by the queue");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        queue.put(1);
        queue.put(2);

        Thread blockingThread = new Thread(() -> {
            try {
                blockProducer(3);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        blockingThread.start();

        timedoutProducer(4);

        rejectProducer(5);

        // Consumer frees up space
        Thread.sleep(1000);
        System.out.println("Consumer consumed: " + queue.take());

        blockingThread.join();
    }
}
