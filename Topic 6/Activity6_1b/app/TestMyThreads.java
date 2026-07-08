package app;

/**
 * Test runner for the topic6-1b project.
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
     * Start both threads and let them interleave.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        MyThread1 thread1 = new MyThread1();
        thread1.start();

        Thread thread2 = new Thread(new MyThread2());
        thread2.start();
    }
}
