package app;

/**
 * Counter demonstrates a shared static counter used by many threads.
 *
 * <p>This version is intentionally not synchronized to demonstrate a concurrency problem.
 */
public class Counter {
    // Shared static counter
    private static int count = 0;

    /**
	 * Default constructor for the {@code Counter} class.
	 * <p>
	 * This constructor initializes a new instance of {@code Counter}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public Counter() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Increment the counter by one (not synchronized).
     * This method can produce race conditions when multiple threads call it concurrently.
     */
    public static void increment() {
        // Read-modify-write without synchronization leads to lost updates
        count = count + 1;
    }

    /**
     * Get the current counter value.
     *
     * @return the current counter value
     */
    public static int getCount() {
        return count;
    }
}
