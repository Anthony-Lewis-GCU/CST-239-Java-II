package app;

/**
 * CounterWorkerFixed demonstrates the corrected behavior using CounterSafe.
 */
public class CounterWorkerFixed {

	/**
	 * Default constructor for the {@code CounterWorkerFixed} class.
	 * <p>
	 * This constructor initializes a new instance of {@code CounterWorkerFixed}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public CounterWorkerFixed() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Main entry point: runs 1000 threads while calling CounterSafe.increment()
     *
     * @param args ignored
     * @throws InterruptedException if join is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        // Print starting value
        System.out.println("Starting counter value: " + CounterSafe.getCount());

        // Create array for 1000 threads; we will run threads that call CounterSafe
        Thread[] threads = new Thread[1000];
        for (int i = 0; i < threads.length; i++) {
            // Create anonymous thread that sleeps random and calls CounterSafe.increment()
            threads[i] = new Thread(() -> {
                try {
                    int delay = java.util.concurrent.ThreadLocalRandom.current().nextInt(1, 1001);
                    Thread.sleep(delay);
                    CounterSafe.increment();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            thread.join();
        }

        // Print final count (expected 1000)
        System.out.println("Final counter value (SAFE): " + CounterSafe.getCount());
    }
}
