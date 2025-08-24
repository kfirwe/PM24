package test;
class PriorityPool {
    private final Worker[] workers;

    public PriorityPool(int numWorkers, int capacity) {
        workers = new Worker[numWorkers];
        for (int i = 0; i < numWorkers; i++) {
            workers[i] = new Worker(capacity, i + 1); // Priority from 1 upwards
            workers[i].start();
        }
    }

    public int addTask(Runnable task, int priority) {
        if (priority < 1 || priority > workers.length) {
            return 0;
        }
        // Try workers starting from the requested priority down to priority 1
        for (int p = priority; p >= 1; p--) {
            int idx = workers.length - p;
            if (workers[idx].add(task)) {
                return p;
            }
        }
        return 0;
    }

    public void stopAll() {
        for (Worker worker : workers) {
            worker.close();
        }
        // Ensure all threads have finished before returning
        for (Worker worker : workers) {
            try {
                worker.join(); // Wait for each worker to finish its task
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}