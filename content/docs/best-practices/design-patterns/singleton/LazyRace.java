// A lazy Singleton with no synchronisation: a slow constructor makes the race easy to see.
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class LazyRace {
    static final AtomicInteger created = new AtomicInteger();

    static class PoolManager {
        private static PoolManager instance;

        private PoolManager() {
            created.incrementAndGet();
            try {
                Thread.sleep(100); // simulates opening real connections
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        static PoolManager getInstance() {
            if (instance == null) {           // both threads can pass this check...
                instance = new PoolManager(); // ...and each create a pool
            }
            return instance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch start = new CountDownLatch(1);
        Runnable task = () -> {
            try {
                start.await(); // release both threads at the same moment
            } catch (InterruptedException e) {
                return;
            }
            PoolManager.getInstance();
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        start.countDown();
        t1.join();
        t2.join();
        // Usually 2, but a race is never guaranteed to happen: that is the point
        System.out.println("Pools created: " + created.get());
    }
}
