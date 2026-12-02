package concurrency.coordination;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueExample {
    private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
    
    public void produce(int num) throws InterruptedException {
        queue.offer(num);
        System.out.println("[" + Thread.currentThread().getName() + "] Offered a number " + num + " to the queue");
    }

    public void consume() throws InterruptedException{
        int num = queue.poll();
        System.out.println("[" + Thread.currentThread().getName() + "] Consumed a number "+ num + " from the queue");
    }

    public static void main(String[] args) {
        ProducerConsumer pcObj = new ProducerConsumer();

        Thread producer1 = new Thread(() -> {
            try {
                for (int num = 0; num < 10; num++) {
                    pcObj.produce(num);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer 1");

        Thread producer2 = new Thread(() -> {
            try {
                for (int num = 0; num < 10; num++) {
                    pcObj.produce(num);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer 2");

        Thread consumer1 = new Thread(() -> {
            try {
                for (int num = 0; num < 10; num++) {
                    pcObj.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer 1");

        Thread consumer2 = new Thread(() -> {
            try {
                for (int num = 0; num < 10; num++) {
                    pcObj.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer 2");

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();
    }
}
