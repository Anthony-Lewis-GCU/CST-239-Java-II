package app;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListComparison {
	public static void main(String[] args) {

	        // Using ArrayList
	        List<String> arrayList = new ArrayList<>();                                 // Create ArrayList
	        arrayList.add("B");                                                         // Add Element B to List
	        arrayList.add("C");                                                         // Add Element C to List

	        
	        long start = System.nanoTime();                                             // Start Timer
	        arrayList.add(0, "A");      												// Insert at beginning
	        arrayList.remove(0);        												// Delete at beginning
	        long end = System.nanoTime();                                               // End Timer
	        System.out.println("ArrayList time: " + (end - start) + " ns");             // Display Timer


	        // Using LinkedList
	        LinkedList<String> linkedList = new LinkedList<>();                         // Create Linked List
	        linkedList.add("B");														// Add Element B to List
	        linkedList.add("C");														// Add Element C to List

	        start = System.nanoTime();													// Start Timer
	        linkedList.addFirst("A");   												// Insert at beginning
	        linkedList.removeFirst();   												// Delete at beginning
	        end = System.nanoTime();													// End Timer
	        System.out.println("LinkedList time: " + (end - start) + " ns");			// Display Timer
	    }
}
