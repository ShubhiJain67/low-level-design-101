package concurrency.scarcity;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class ResourcePool<T> {
    private final BlockingQueue<T> pool;

    public ResourcePool(int size){
        pool = new ArrayBlockingQueue<>(size);
    }

    public void add(T resource) throws InterruptedException{
        pool.put(resource);
    }

    public T acquire() throws InterruptedException{
        T resource = pool.poll(1, TimeUnit.SECONDS);
        if(resource == null){
            throw new IllegalStateException("Resource acquisition timed out");
        }
        return resource;
    }

    public void release(T resource) throws InterruptedException{
        if (resource == null){
            return;
        }
        pool.put(resource);
    }

    public static void main(String[] args) throws InterruptedException{
        ResourcePool<String> pool = new ResourcePool<>(3);

        pool.add("Connection-1");
        pool.add("Connection-2");
        pool.add("Connection-3");
        for (int i = 0; i < 10; i++) {
            int taskId = i;
            Thread thread = new Thread(()->{
                String connection = null;
                try {
                    System.err.println("Task " + taskId + " requested for a connection");
                    connection = pool.acquire();
                    System.err.println("Task " + taskId + " has been started via connection " + connection);
                    Thread.sleep(1000);
                    System.err.println("Task " + taskId + " has been ended via connection " + connection);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                } finally {
                    if(connection != null){
                        try {
                            pool.release(connection);
                            System.err.println("Task " + taskId + " released a connection " + connection);
                        } catch (InterruptedException ex) {
                            System.getLogger(ResourcePool.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                        }
                    }
                }
            });
            thread.start();
        }
    }
}
