package app;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket; 

/**
 * Client implements a simple socket client that connects to a server, sends messages,
 * and prints server responses.
 */
public class Client {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    /**
	 * Default constructor for the {@code Client} class.
	 * <p>
	 * This constructor initializes a new instance of {@code Client}.
	 * Currently, it does not perform any setup or initialization logic,
	 * but serves as a placeholder for future enhancements.
	 * </p>
	 */
    public Client() {
    	// No Initialization required at this point in the project
    }
    
    /**
     * Start the client by connecting to the provided host and port.
     *
     * @param host host name or IP to connect to
     * @param port port to connect to
     * @throws IOException if socket fails
     */
    public void start(String host, int port) throws IOException {
        // Create a socket that connects to the server
        socket = new Socket(host, port);
        System.out.println("Client connected to " + host + ":" + port);

        // Prepare writer and reader for line-based communication
        out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    /**
     * Send a message to the server and wait for response.
     *
     * @param message message to send
     * @return server response line
     * @throws IOException if I/O fails
     */
    public String sendMessage(String message) throws IOException {
        // Send the message
        out.println(message);
        // Read and return server response (blocking)
        String response = in.readLine();
        return response;
    }

    /**
     * Cleanup socket and streams.
     *
     * @throws IOException if I/O fails
     */
    public void cleanup() throws IOException {
        if (in != null) in.close();
        if (out != null) out.close();
        if (socket != null && !socket.isClosed()) socket.close();
        System.out.println("Client cleaned up and exiting.");
    }
    
    /**
     * Main entry point for the Client application.
     * <p>
     * Connects to the local server on port 6666, sends nine messages
     * (sleeping 5 seconds between each send), and prints the server's
     * response for every message. The ninth message is the quit message ".".
     * </p>
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Client client = new Client();
        try {
            // Use local host
            String host = InetAddress.getLocalHost().getHostAddress();
            client.start(host, 6666);

            // Send 9 messages, sleeping 5 seconds between sends
            for (int i = 1; i <= 9; i++) {
                String msg = (i == 9) ? "." : "Message " + i;
                System.out.println("Sending: " + msg);
                String resp = client.sendMessage(msg);
                System.out.println("Server replied: " + resp);

                // Sleep 5 seconds between messages (Part 3 requirement)
                if (i < 9) {
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Client I/O error: " + e.getMessage());
        } finally {
            try {
                client.cleanup();
            } catch (IOException e) {
                System.err.println("Client cleanup error: " + e.getMessage());
            }
        }
    }
}
