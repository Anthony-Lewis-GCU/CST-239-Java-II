package app;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Server implements a simple synchronous socket server that accepts one client,
 * reads lines, and responds "OK" for normal messages and "QUIT" when client sends ".".
 */
public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    /**
	 * Default constructor for the {@code Server} class.
	 * <p>
	 * This constructor initializes a new instance of {@code Server}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public Server() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Start the server listening on the given port.
     *
     * @param port port to bind
     * @throws IOException if socket I/O fails
     */
    public void start(int port) throws IOException {
        // Create ServerSocket bound to the specified port
        serverSocket = new ServerSocket(port);
        System.out.println("Server started, waiting for client on port " + port + "...");

        // Wait for a client connection (blocking)
        clientSocket = serverSocket.accept();
        System.out.println("Client connected: " + clientSocket.getRemoteSocketAddress());

        // Wrap output and input streams for line-oriented communication
        out = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        // Loop reading client messages
        String message;
        while ((message = in.readLine()) != null) {
            // Print incoming message to the server console
            System.out.println("Received from client: " + message);
            // If client sends ".", return QUIT and break
            if (".".equals(message)) {
                out.println("QUIT");
                System.out.println("Quit message received. Closing connection.");
                break;
            } else {
                // Send OK response for other messages
                out.println("OK");
            }
        }
    }

    /**
     * Cleanup resources: close readers, writers, sockets.
     *
     * @throws IOException if closing fails
     */
    public void cleanup() throws IOException {
        // Close resources carefully, checking for nulls
        if (in != null) in.close();
        if (out != null) out.close();
        if (clientSocket != null && !clientSocket.isClosed()) clientSocket.close();
        if (serverSocket != null && !serverSocket.isClosed()) serverSocket.close();
        System.out.println("Server cleaned up and exiting.");
    }

    /**
     * Main method: instantiate and run server until client quits.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.start(6666); // will block until quit message arrives
        } catch (IOException e) {
            System.err.println("Server I/O error: " + e.getMessage());
        } finally {
            try {
                server.cleanup();
            } catch (IOException e) {
                System.err.println("Server cleanup error: " + e.getMessage());
            }
        }
    }
}
