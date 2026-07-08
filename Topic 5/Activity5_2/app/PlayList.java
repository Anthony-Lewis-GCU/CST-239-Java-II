package app;

import java.util.ArrayList;

/**
 * Demonstrates the use of {@link ArrayList} in Java, including creating lists,
 * adding elements, accessing first elements, and iterating using for and while loops.
 * 
 * This example uses two lists:
 * <ul>
 *     <li>An Integer list with 5 numbers</li>
 *     <li>A String list with 5 natural elements (Fire, Water, Earth, Wind, Spirit)</li>
 * </ul>
 */
public class PlayList {
	/**
     * Default constructor for the {@code PlayList} class.
     * 
     * Since this class is used only for running demonstrations
     * inside the {@code main} method, the constructor does not
     * perform any initialization and is not used directly.
     */
    public PlayList() {
    	
    }
    
    /**
     * The main method that runs the ArrayList demonstration.
     * 
     * Steps include:
     * <ol>
     *     <li>Create two ArrayLists and add 5 elements to each</li>
     *     <li>Print the first element of each list</li>
     *     <li>Print the Integer list using a for loop</li>
     *     <li>Print the String list using a while loop</li>
     *     <li>Print a completion message</li>
     * </ol>
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // -------------------------------
        // Part (b) - Create an ArrayList of Integers
        // -------------------------------
        ArrayList<Integer> intList = new ArrayList<>();
        // Add 5 integers to the list
        intList.add(10);
        intList.add(20);
        intList.add(30);
        intList.add(40);
        intList.add(50);

        // -------------------------------
        // Part (c) - Create an ArrayList of Strings
        // -------------------------------
        ArrayList<String> stringList = new ArrayList<>();
        // Add 5 strings to the list (natural elements)
        stringList.add("Fire");
        stringList.add("Water");
        stringList.add("Earth");
        stringList.add("Wind");
        stringList.add("Spirit");

        // -------------------------------
        // Part (d) - Print the first element of each ArrayList
        // -------------------------------
        System.out.println("First element of Integer List: " + intList.get(0)); // Access first Integer
        System.out.println("First element of String List: " + stringList.get(0)); // Access first String

        // -------------------------------
        // Part (e) - Print the Integer List using a for loop
        // -------------------------------
        System.out.println("\nInteger List using for loop:");
        for (int i = 0; i < intList.size(); i++) {
            // Print each integer in the list
            System.out.println(intList.get(i));
        }

        // -------------------------------
        // Part (f) - Print the String List using a while loop
        // -------------------------------
        System.out.println("\nString List using while loop:");
        int index = 0; // Initialize counter for while loop
        while (index < stringList.size()) {
            // Print each string in the list
            System.out.println(stringList.get(index));
            index++; // Increment counter
        }

        // -------------------------------
        // Part (g) - Program completes here
        // -------------------------------
        System.out.println("\nApplication finished running.");
    }
}
