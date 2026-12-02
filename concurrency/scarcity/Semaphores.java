package concurrency.scarcity;

import java.util.concurrent.Semaphore;

public class Semaphores {
    private static final Semaphore semaphore = new Semaphore(3);
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            int taskId = i;
            Thread thread = new Thread(()->{
                try {
                    semaphore.acquire();
                    System.err.println("Task " + taskId + " has been started");
                    Thread.sleep(1000);
                    System.err.println("Task " + taskId + " has been ended");
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                } finally {
                    semaphore.release();
                }
            });
            thread.start();
        }
    }
}
