public class CreateThread {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> System.out.println("Worker thread is running."));
        worker.start();
        worker.join();
        System.out.println("Main thread finished.");
    }
}
