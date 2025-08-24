package test;
import java.util.concurrent.atomic.AtomicBoolean;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Worker extends Thread {
    private final int capacity;
    private final BlockingQueue<Runnable> queue;
    private final AtomicBoolean isRunning = new AtomicBoolean(true);  // Graceful shutdown flag

    public Worker(int capacity, int priority){
        this.capacity = capacity;
        this.queue = new ArrayBlockingQueue<>(capacity);
        this.setPriority(priority);
        // Don't start automatically - wait for explicit start() call
    }

    public boolean add(Runnable task){
        if(isRunning.get()) {
            boolean result = queue.offer(task);
            return result;
        }
        return false;
    }

    @Override
    public void run(){
        try {
            // Small delay to allow all tasks to be added first
            Thread.sleep(50);
            
            while (isRunning.get()) {
                Runnable task = queue.poll(100, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (task != null) {
                    task.run();
                }
            }
            // Process remaining tasks after shutdown
            Runnable task;
            while ((task = queue.poll()) != null) {
                task.run();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void close() {
        isRunning.set(false);
        this.interrupt();  // Interrupt the thread in case it's waiting
    }
}


