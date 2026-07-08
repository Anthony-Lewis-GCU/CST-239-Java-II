package app;

/**
 * Simple test runner that starts MyThread1 and MyThread2.
 */
public class TestMyThreads {

	/**
	 * Default constructor for the {@code TestMyThreads} class.
	 * <p>
	 * This constructor initializes a new instance of {@code TestMyThreads}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
	public TestMyThreads() {
	    // TODO Auto-generated method stub
	}

    
    /**
     * Main method: creates and starts the threads.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        // Create an instance of MyThread1 and start it
        MyThread1 thread1 = new MyThread1();
        thread1.start();

        // Create an instance of MyThread2, wrap it in a Thread, and start it
        Runnable runnable1 = new MyThread2();
        Thread thread2 = new Thread(runnable1);
        thread2.start();
    }
}
