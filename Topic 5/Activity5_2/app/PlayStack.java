package app;

import java.util.Stack;

/**
 * The {@code PlayStack} class demonstrates the basic functionality of the
 * Java {@link Stack} collection using both Integer and String data types.
 * 
 * This application performs the following operations:a
 * <ul>
 *     <li>Creates a stack of integers and pushes five elements.</li>
 *     <li>Creates a stack of strings and pushes five elements.</li>
 *     <li>Prints the size and second element of each stack.</li>
 *     <li>Prints the integer stack using {@code toString()}.</li>
 *     <li>Prints and empties the string stack using a {@code while} loop.</li>
 *     <li>Displays a completion message when finished.</li>
 * </ul>
 *
 * This class contains only a {@code main} method and is intended
 * purely for demonstration and testing purposes.
 */
public class PlayStack {
	/**
     * Default constructor for the {@code PlayStack} class.
     * 
     * Since this class is used only for running demonstrations
     * inside the {@code main} method, the constructor does not
     * perform any initialization and is not used directly.
     */
    public PlayStack() {
    	
    }
    
    /**
     * The entry point of the application. Demonstrates the use of
     * {@link Stack} operations including push, get, pop, size,
     * and iteration using loops.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // -------------------------------
        // Part (b) - Create a Stack of Integers
        // -------------------------------
        Stack<Integer> intStack = new Stack<>();

        // Push 5 integers onto the stack
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        intStack.push(40);
        intStack.push(50);

        // -------------------------------
        // Part (c) - Create a Stack of Strings
        // -------------------------------
        Stack<String> stringStack = new Stack<>();

        // Push 5 strings onto the stack
        stringStack.push("Fire");
        stringStack.push("Water");
        stringStack.push("Earth");
        stringStack.push("Wind");
        stringStack.push("Spirit");

        // -------------------------------
        // Part (d) - Print size and 2nd element for each stack
        // -------------------------------
        System.out.println("Integer Stack Size: " + intStack.size() +
                ", 2nd Element: " + intStack.get(1));

        System.out.println("String Stack Size: " + stringStack.size() +
                ", 2nd Element: " + stringStack.get(1));

        // -------------------------------
        // Part (e) - Print Integer Stack using toString()
        // -------------------------------
        System.out.println("\nInteger Stack (using toString()):");
        System.out.println(intStack.toString());

        // -------------------------------
        // Part (f) - Print String Stack using while loop
        // -------------------------------
        System.out.println("\nString Stack (using while loop):");

        while (!stringStack.isEmpty()) {
            // Pop top element each iteration
            System.out.println(stringStack.pop());
        }

        // -------------------------------
        // Part (g) - Application finished
        // -------------------------------
        System.out.println("\nApplication finished running.");
    }
}
