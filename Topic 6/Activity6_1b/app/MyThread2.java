package app;

/**
 * MyThread2 for the complex example: implements Runnable and prints 100 messages,
 * sleeping 500 ms after each print.
 */
public class MyThread2 implements Runnable {

	/**
	 * Default constructor for the {@code MyThread2} class.
	 * <p>
	 * This constructor initializes a new instance of {@code MyThread2}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
	public MyThread2() {
	    // TODO Auto-generated method stub
	}
	
	/**
     * Print 100 messages and sleep 500ms after each print.
     */
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            // Print unique message including the iteration number
            System.out.println("MyThread2 - iteration " + i + " on thread " + Thread.currentThread().getName());

            try {
                // Sleep to allow scheduling and to demonstrate interleaving
                Thread.sleep(500); // 500 milliseconds
            } catch (InterruptedException e) {
                // If interrupted, re-interrupt the thread and stop
                Thread.currentThread().interrupt();
                System.out.println("MyThread2 interrupted");
                break;
            }
        }
    }
}