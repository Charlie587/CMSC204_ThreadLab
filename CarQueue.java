import java.util.Queue;
import java.util.LinkedList;
import java.util.Random;

public class CarQueue {

    private Queue<Integer> queue;
    private Random random;

    // Constructor
    public CarQueue() {
        queue = new LinkedList<>();
        random = new Random();

        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }

    //(1) Add random directions to the queue
    public void addToQueue() {

        class QueueRunnable implements Runnable {

            public void run() {
                try {
                    while (true) {
                        synchronized (queue) {
                            queue.add(random.nextInt(4));
                            queue.notifyAll();
                        }

                        Thread.sleep(500);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        Runnable r = new QueueRunnable();
        Thread t = new Thread(r);
        t.setDaemon(true);
        t.start();
    }

    //(2) Remove and return a direction
    public Integer deleteQueue() throws InterruptedException {
        synchronized (queue) {
            while (queue.isEmpty()) {
                queue.wait();
            }

            return queue.remove();
        }
    }
}