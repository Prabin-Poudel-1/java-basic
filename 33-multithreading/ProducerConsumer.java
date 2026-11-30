import java.util.ArrayDeque;
import java.util.Queue;

public class ProducerConsumer {
    private static final Queue<Integer> buffer = new ArrayDeque<>();
    private static final int CAPACITY = 3, STOP = -1;
    private static void put(int value) throws InterruptedException { synchronized(buffer){while(buffer.size()==CAPACITY)buffer.wait();buffer.add(value);buffer.notifyAll();} }
    private static int take() throws InterruptedException { synchronized(buffer){while(buffer.isEmpty())buffer.wait();int value=buffer.remove();buffer.notifyAll();return value;} }
    public static void main(String[] args) throws InterruptedException {
        Thread producer=new Thread(()->{try{for(int i=1;i<=5;i++){put(i);System.out.println("Produced "+i);}put(STOP);}catch(InterruptedException e){Thread.currentThread().interrupt();}});
        Thread consumer=new Thread(()->{try{while(true){int value=take();if(value==STOP)break;System.out.println("Consumed "+value);}}catch(InterruptedException e){Thread.currentThread().interrupt();}});
        producer.start();consumer.start();producer.join();consumer.join();System.out.println("Finished.");
    }
}
