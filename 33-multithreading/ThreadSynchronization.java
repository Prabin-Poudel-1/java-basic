public class ThreadSynchronization {
    private static int total = 0;
    private static synchronized void increment() { total++; }
    public static void main(String[] args) throws InterruptedException {
        Thread[] workers = new Thread[4];
        for (int i=0;i<workers.length;i++) workers[i]=new Thread(() -> { for(int j=0;j<10000;j++) increment(); });
        for(Thread worker:workers) worker.start();
        for(Thread worker:workers) worker.join();
        System.out.println("Final counter: " + total);
    }
}
