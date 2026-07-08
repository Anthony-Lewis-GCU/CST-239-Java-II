package app;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Demonstrates the use of {@link HashMap} in Java, including creating maps,
 * adding elements, iterating with for and while loops, checking size and emptiness,
 * and clearing all elements.
 * 
 * This example uses two maps:
 * <ul>
 *     <li>An Integer map with numbers as keys and strings as values</li>
 *     <li>A String map with letters as keys and fruit names as values</li>
 * </ul>
 */
public class PlayMap {
	/**
     * Default constructor for the {@code PlayMap} class.
     * 
     * Since this class is used only for running demonstrations
     * inside the {@code main} method, the constructor does not
     * perform any initialization and is not used directly.
     */
    public PlayMap() {
    	
    }
    /**
     * The main method that runs the HashMap demonstration.
     * 
     * Steps include:
     * <ol>
     *     <li>Create two HashMaps and add 5 elements to each</li>
     *     <li>Print size and check if empty</li>
     *     <li>Print Integer map using a while loop</li>
     *     <li>Print String map using a for loop</li>
     *     <li>Clear all elements from both maps</li>
     *     <li>Print final sizes to verify clearing</li>
     * </ol>
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // -------------------------------
        // Part (b) - Create a HashMap of Integers
        // -------------------------------
        HashMap<Integer, String> intMap = new HashMap<>();
        // Add 5 numbers (keys) with corresponding string values
        intMap.put(1, "One");
        intMap.put(2, "Two");
        intMap.put(3, "Three");
        intMap.put(4, "Four");
        intMap.put(5, "Five");

        // -------------------------------
        // Part (c) - Create a HashMap of Strings
        // -------------------------------
        HashMap<String, String> stringMap = new HashMap<>();
        // Add 5 strings (keys) with corresponding fruit names as values
        stringMap.put("A", "Fire");
        stringMap.put("B", "Water");
        stringMap.put("C", "Earth");
        stringMap.put("D", "Wind");
        stringMap.put("E", "Spirit");

        // -------------------------------
        // Part (d) - Print size and check if empty
        // -------------------------------
        System.out.println("Integer Map Size: " + intMap.size() + ", Is Empty? " + intMap.isEmpty());
        System.out.println("String Map Size: " + stringMap.size() + ", Is Empty? " + stringMap.isEmpty());

        // -------------------------------
        // Part (e) - Print Integer Map using a while loop
        // -------------------------------
        System.out.println("\nInteger Map contents (using while loop):");
        
        // Use an iterator to loop through the entry set of intMap
        Iterator<Map.Entry<Integer, String>> iterator = intMap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, String> entry = iterator.next();
            // Print the key and value of each entry
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // -------------------------------
        // Part (f) - Print String Map using a for loop
        // -------------------------------
        System.out.println("\nString Map contents (using for loop):");
        
        // Use a for-each loop to iterate through the entry set of stringMap
        for (Map.Entry<String, String> entry : stringMap.entrySet()) {
            // Print the key and value of each entry
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // -------------------------------
        // Part (g) - Remove all elements from each map
        // -------------------------------
        intMap.clear();       // Removes all key-value pairs from intMap
        stringMap.clear();    // Removes all key-value pairs from stringMap

        // Print size and emptiness after clearing
        System.out.println("\nAfter clearing:");
        System.out.println("Integer Map Size: " + intMap.size() + ", Is Empty? " + intMap.isEmpty());
        System.out.println("String Map Size: " + stringMap.size() + ", Is Empty? " + stringMap.isEmpty());

        // -------------------------------
        // Part (h) - Program completes here
        // -------------------------------
        System.out.println("\nApplication finished running.");
    }
}
