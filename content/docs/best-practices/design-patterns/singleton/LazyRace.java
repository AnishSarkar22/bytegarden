// A lazy Singleton with no synchronisation: two threads can each create their own instance.
public class LazyRace {

    static class PoolManager {
        private static PoolManager instance;

        private PoolManager() {
            System.out.println("Pool created");
            try {
                Thread.sleep(100); // simulates opening real connections
            } catch (InterruptedException e) {
                // ignored in this demo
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
        Runnable task = () -> PoolManager.getInstance();
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        // Usually prints "Pool created" twice, but a race is never guaranteed: that is the point
    }
}
