package app;

/**
 * CounterWorker demonstrates race condition by starting 1000 CounterThread instances
 * that increment a shared Counter (unsafe Counter class).
 */
public class CounterWorker {

	/**
	 * Default constructor for the {@code CounterWorker} class.
	 * <p>
	 * This constructor initializes a new instance of {@code CounterWorker}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public CounterWorker() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Main entry point: runs 1000 threads that increment Counter and shows final result.
     *
     * @param args ignored
     * @throws InterruptedException if join is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        // Print starting value
        System.out.println("Starting counter value: " + Counter.getCount());

        // Create array for 1000 threads
        Thread[] threads = new Thread[1000];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new CounterThread();
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            thread.join();
        }

        // Print final count (expected 1000 but likely less due to race condition)
        System.out.println("Final counter value (UNSAFE): " + Counter.getCount());
    }
}
