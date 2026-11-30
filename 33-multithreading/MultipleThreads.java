public class MultipleThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread[] workers = new Thread[3];
        for (int i = 0; i < workers.length; i++) {
            final int workerNumber = i + 1;
            workers[i] = new Thread(() -> System.out.println("Worker " + workerNumber + " is running."));
            workers[i].start();
        }
        for (Thread worker : workers) worker.join();
        System.out.println("All workers finished.");
    }
}
