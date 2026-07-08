package app;

/**
 * MyThread1 demonstrates creating a thread by extending Thread.
 *
 * <p>When started, the thread prints a line identifying the class and current thread name.
 */
public class MyThread1 extends Thread {

    /**
     * The thread entry point. Prints a message identifying this thread class.
     */
    @Override
    public void run() {
        // Print message to console identifying this class / thread
        System.out.println("Running MyThread1 on thread: " + Thread.currentThread().getName());
    }
}