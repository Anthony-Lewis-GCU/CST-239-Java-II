package app;

/**
 * MyThread1 for the complex example: extends Thread and prints 100 messages,
 * sleeping 1000 ms after each print.
 */
public class MyThread1 extends Thread {

	/**
	 * Default constructor for the {@code MyThread1} class.
	 * <p>
	 * This constructor initializes a new instance of {@code MyThread1}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
	public MyThread1() {
	    // TODO Auto-generated method stub
	}
	
	/**
     * Print 100 messages and sleep 1000ms after each print.
     */
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            // Print unique message including the iteration number
            System.out.println("MyThread1 - iteration " + i + " on thread " + Thread.currentThread().getName());

            try {
                // Sleep to allow scheduling and to demonstrate interleaving
                Thread.sleep(1000); // 1000 milliseconds
            } catch (InterruptedException e) {
                // If interrupted, re-interrupt the thread and break
                Thread.currentThread().interrupt();
                System.out.println("MyThread1 interrupted");
                break;
            }
        }
    }
}