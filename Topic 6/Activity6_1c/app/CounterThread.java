package app;

import java.util.concurrent.ThreadLocalRandom;

/**
 * CounterThread sleeps for a random time (1-1000 ms) then increments the shared counter.
 */
public class CounterThread extends Thread {

	/**
	 * Default constructor for the {@code CounterThread} class.
	 * <p>
	 * This constructor initializes a new instance of {@code CounterThread}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public CounterThread() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * The run method sleeps a random time between 1 and 1000 ms then increments the counter.
     */
    @Override
    public void run() {
        try {
            // Generate random sleep in range [1, 1000]
            int delay = ThreadLocalRandom.current().nextInt(1, 1001);
            Thread.sleep(delay);
            // Increment the counter (intentional choose either Counter or CounterSafe)
            Counter.increment(); // for unsafe run; change to CounterSafe.increment() to see fixed behavior
            // If you want to test fixed behavior, modify the above to call CounterSafe.increment();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("CounterThread interrupted");
        }
    }
}
