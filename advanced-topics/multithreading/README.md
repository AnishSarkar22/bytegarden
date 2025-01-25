# Multithreading

## Thread Basics

- Multithreading allows concurrent execution of multiple parts of a program
- Each thread represents an independent path of execution
- Threads share the same memory space and resources

## Thread Lifecycle

1. **New:** Thread is created but not yet started
2. **Runnable:** Thread is ready for execution and scheduled
3. **Running:** Thread is currently executing
4. **Blocked/Waiting:** Thread is temporarily inactive (waiting for I/O or another thread)
5. **Terminated:** Thread has completed its execution

## Creating Threads

### Using Thread Class

```java
class MyThread extends Thread {
    public void run() {
        // Code to be executed in thread
    }
}

// Usage
MyThread thread = new MyThread();
thread.start();
```

### Using Runnable Interface

```java
class MyRunnable implements Runnable {
    public void run() {
        // Code to be executed in thread
    }
}

// Usage
Thread thread = new Thread(new MyRunnable());
thread.start();
```

## Thread Methods

1. `start()` - Begins thread execution
2. `sleep(long millis)` - Pauses thread for specified milliseconds
3. `join()` - Waits for thread to die
4. `yield()` - Suggests thread to pause and let others execute

## Thread Synchronization

- Prevents multiple threads from accessing shared resources simultaneously

1. Example using `synchronized` keyword:

   ```java
   synchronized void method() {
       // Only one thread can execute this at a time
   }

   // OR

   synchronized(object) {
       // Synchronized block
   }
   ```

2. Example using `Locks`:

   ```java
   import java.util.concurrent.locks.Lock;
   import java.util.concurrent.locks.ReentrantLock;

   class Counter {
       private Lock lock = new ReentrantLock();
       private int count = 0;

       void increment() {
           lock.lock();
           try {
               count++;
           } finally {
               lock.unlock();
           }
       }
   }
   ```

3, Example using `wait()` and `notify()`:

   ```java
    class SharedResource {
      synchronized void consume() {
        while (/* condition */) {
            wait();
        }
        // Consume resource
        notify();
      }

      synchronized void produce() {
        // Produce resource
        notify();
      }
    }
  ```

## Thread Pool

- Manages and reuses threads
- Improves performance by reducing thread creation overhead
- Example

```java
ExecutorService executor = Executors.newFixedThreadPool(5);
executor.submit(new Task());
```

## Common Issues

### Deadlock

- Deadlock occurs when two or more threads are blocked forever, waiting for each other
- Prevention:
  1. Lock ordering
  2. Timeout mechanisms
  3. Deadlock detection
- Example:

  ```java
  class DeadlockExample {
    private Object lock1 = new Object();
    private Object lock2 = new Object();
    
    void method1() {
        synchronized(lock1) {
            synchronized(lock2) {
                // Method code
            }
        }
    }
    
    void method2() {
        synchronized(lock2) {
            synchronized(lock1) {
                // Method code
            }
        }
    }
  }
  ```

- For another example, see [this code](DeadlockExample.java)

### Race Conditions

- Race conditions occur when multiple threads access shared resources simultaneously
- Prevention:
  1. Synchronization
  2. Atomic operations
  3. Thread-safe collections
- Example:

  ```java
  class UnsafeCounter {
    private int count = 0;
    
    // This method is not thread-safe
    void increment() {
        count++; // This is not an atomic operation
    }
  }
  ```

### Thread Safety

Strategies of achieving thread safety:

1. Synchronization

      ```java
      class ThreadSafeCounter {
        private volatile int count = 0;
    
        synchronized void increment() {
          count++;
        }
      } 
      ```

2. Using Atomic Classes

      ```java
      import java.util.concurrent.atomic.AtomicInteger;

      class ThreadSafeCounter {
        private AtomicInteger count = new AtomicInteger(0);
    
        void increment() {
          count.incrementAndGet();
        }
      }
      ```

3. Using Thread-Safe Collections

      ```java
      import java.util.concurrent.ConcurrentHashMap;
      import java.util.concurrent.CopyOnWriteArrayList;

      ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
      CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
      ```
