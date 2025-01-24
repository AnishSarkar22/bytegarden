class DeadlockExample {
    private Object lock1 = new Object();
    private Object lock2 = new Object();
    
    void method1() {
        System.out.println("Thread 1: Attempting to acquire lock1");
        synchronized(lock1) {
            System.out.println("Thread 1: Acquired lock1");
            try {
                Thread.sleep(100); // Delay to ensure deadlock
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 1: Attempting to acquire lock2");
            synchronized(lock2) {
                System.out.println("Thread 1: Acquired lock2");
            }
        }
    }
    
    void method2() {
        System.out.println("Thread 2: Attempting to acquire lock2");
        synchronized(lock2) {
            System.out.println("Thread 2: Acquired lock2");
            try {
                Thread.sleep(100); // Delay to ensure deadlock
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 2: Attempting to acquire lock1");
            synchronized(lock1) {
                System.out.println("Thread 2: Acquired lock1");
            }
        }
    }

    public static void main(String[] args) {
        final DeadlockExample deadlock = new DeadlockExample();
        
        // Create and start first thread
        Thread thread1 = new Thread(() -> {
            deadlock.method1();
        });
        
        // Create and start second thread
        Thread thread2 = new Thread(() -> {
            deadlock.method2();
        });
        
        thread1.start();
        thread2.start();
    }
}