package app;

/**
 * MyThread2 demonstrates creating a thread by implementing Runnable.
 *
 * <p>When run() is invoked, it prints a message identifying the class and current thread name.
 */
public class MyThread2 implements Runnable {

    /**
     * Runnable entry point. Prints a message identifying this Runnable implementation.
     */
    @Override
    public void run() {
        // Print message to console identifying this class / thread
        System.out.println("Running MyThread2 on thread: " + Thread.currentThread().getName());
    }
}
