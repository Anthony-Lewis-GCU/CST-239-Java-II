package app;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Demonstrates the use of {@link Queue} in Java, including creating queues,
 * adding elements, accessing head elements, printing size, iterating using while loops,
 * and using {@link Queue#toString()}.
 */
public class PlayQueue {
	/**
     * Default constructor for the {@code PlayQueue} class.
     * 
     * Since this class is used only for running demonstrations
     * inside the {@code main} method, the constructor does not
     * perform any initialization and is not used directly.
     */
    public PlayQueue() {
    	
    }
    
    /**
     * The main method that runs the Queue demonstration.
     * 
     * Steps include:
     * <ol>
     *     <li>Create two Queues and add 5 elements to each</li>
     *     <li>Print the size and head element of each queue</li>
     *     <li>Print the Integer queue using toString()</li>
     *     <li>Print the String queue using a while loop</li>
     *     <li>Run the application and display output</li>
     * </ol>
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // -------------------------------
        // Part (b) - Create a Queue of Integers
        // -------------------------------
        Queue<Integer> intQueue = new LinkedList<>();
        // Add 5 integers to the queue
        intQueue.add(10);
        intQueue.add(20);
        intQueue.add(30);
        intQueue.add(40);
        intQueue.add(50);

        // -------------------------------
        // Part (c) - Create a Queue of Strings
        // -------------------------------
        Queue<String> stringQueue = new LinkedList<>();
        // Add 5 strings to the queue
        stringQueue.add("Fire");
        stringQueue.add("Water");
        stringQueue.add("Earth");
        stringQueue.add("Wind");
        stringQueue.add("Spirit");

        // -------------------------------
        // Part (d) - Print size and head element for each queue
        // -------------------------------
        System.out.println("Integer Queue Size: " + intQueue.size() + ", Head Element: " + intQueue.peek());
        System.out.println("String Queue Size: " + stringQueue.size() + ", Head Element: " + stringQueue.peek());

        // -------------------------------
        // Part (e) - Print Integer Queue using toString()
        // -------------------------------
        System.out.println("\nInteger Queue contents using toString():");
        System.out.println(intQueue.toString());

        // -------------------------------
        // Part (f) - Print String Queue using a while loop
        // -------------------------------
        System.out.println("\nString Queue contents using while loop:");
        while (!stringQueue.isEmpty()) {
            // Remove and print the head element of the queue
            System.out.println(stringQueue.poll());
        }

        // -------------------------------
        // Part (g) - Run the application
        // -------------------------------
        System.out.println("\nApplication finished running.");
    }
}
