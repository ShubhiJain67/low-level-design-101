package concurrency.coordination;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 5;
    private final Object lock = new Object();

    public void produce(int num) throws InterruptedException {
        synchronized (lock) {
            while(queue.size() == capacity){
                System.out.println("[" + Thread.currentThread().getName() + "] Producer is waiting for the queue to get empty space");
                lock.wait();
            }
            queue.offer(num);
            System.out.println("[" + Thread.currentThread().getName() + "] Offered a number " + num + " to the queue");
            lock.notifyAll();
        }
        
    }

    public void consume() throws InterruptedException{
        synchronized (lock) {
            while(queue.isEmpty()){
                System.out.println("[" + Thread.currentThread().getName() + "] Consumer is waiting for the queue to receive a message");
                lock.wait();
            }
            int num = queue.poll();
            System.out.println("[" + Thread.currentThread().getName() + "] Consumed a number "+ num + " from the queue");
            lock.notifyAll();
        }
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
