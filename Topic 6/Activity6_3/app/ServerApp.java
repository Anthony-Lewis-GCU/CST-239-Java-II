package app;

/**
 * ServerApp demonstrates running the Server in a separate thread while the main app remains responsive.
 */
public class ServerApp {

	/**
	 * Default constructor for the {@code ServerApp} class.
	 * <p>
	 * This constructor initializes a new instance of {@code ServerApp}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public ServerApp() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Start the ServerThread and print dots while it's still running.
     *
     * @param args ignored
     * @throws InterruptedException if sleep is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        ServerThread serverThread = new ServerThread();
        serverThread.start();
        System.out.println("ServerApp started ServerThread. Main will print dots while server runs.");

        // Loop while server thread is still alive; print a dot and sleep for 5 seconds as required
        while (serverThread.isAlive()) {
            System.out.print("."); // print dot to console to show main thread activity
            Thread.sleep(5000);     // sleep 5 seconds between dots
        }

        System.out.println("\nServerThread has finished. ServerApp exiting.");
    }
}