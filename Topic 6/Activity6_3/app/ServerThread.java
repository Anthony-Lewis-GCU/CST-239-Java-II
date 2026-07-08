package app;

/**
 * ServerThread wraps Server into a background thread so the server runs concurrently.
 */
public class ServerThread extends Thread {

	/**
	 * Default constructor for the {@code ServerThread} class.
	 * <p>
	 * This constructor initializes a new instance of {@code ServerThread}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */ 
    public ServerThread() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Runs the Server on port 6666 and cleans up when done.
     */
    @Override
    public void run() {
        Server server = new Server();
        try {
            server.start(6666); // blocks until quit message received
        } catch (Exception e) {
            System.err.println("ServerThread encountered exception: " + e.getMessage());
        } finally {
            try {
                server.cleanup();
            } catch (Exception e) {
                System.err.println("ServerThread cleanup error: " + e.getMessage());
            }
        }
    }
}
