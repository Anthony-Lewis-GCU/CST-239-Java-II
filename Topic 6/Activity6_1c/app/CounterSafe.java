package app;

/**
 * CounterSafe provides a thread-safe counter using synchronized access.
 */
public class CounterSafe {
    // Shared static counter
    private static int count = 0;

    /**
	 * Default constructor for the {@code CounterSafe} class.
	 * <p>
	 * This constructor initializes a new instance of {@code CounterSafe}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public CounterSafe() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Increment the counter in a synchronized manner to avoid race conditions.
     */
    public static synchronized void increment() {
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
