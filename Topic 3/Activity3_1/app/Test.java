package app;

import java.util.Arrays;

/**
 * The Test class demonstrates creating Person objects and testing
 * object identity and equality. It also tests movement methods
 * from the PersonInterface and the Comparable implementation
 * by sorting arrays of Person objects.
 */
public class Test {

    /**
     * Default constructor for Test.
     * No initialization is required for this class.
     */
    public Test() {
        // No initialization required
    }
    
    /**
     * Main method serves as the entry point for the program.
     * It performs the following actions:
     * <ul>
     *     <li>Creates Person objects with and without age</li>
     *     <li>Tests object identity using '=='</li>
     *     <li>Tests object equality using equals()</li>
     *     <li>Tests walk(), run(), isWalking(), and isRunning() methods</li>
     *     <li>Sorts arrays of Person objects using the Comparable interface</li>
     *     <li>Prints the results of all actions to the console</li>
     * </ul>
     *
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        // Create two Person objects with different names
        Person person1 = new Person("Justine", "Reha");
        Person person2 = new Person("Brianna", "Reha");
        
        // Create a third Person as a copy of person1
        Person person3 = new Person(person1);

        // Test object identity using '==' (compares memory addresses)
        if(person1 == person2) {
            System.out.println("These persons are identical using ==");
        } else {
            System.out.println("These persons are not identical using ==");
        }
        
        // Test object equality using equals() (compares content)
        if(person1.equals(person2)) {
            System.out.println("These persons are identical using equals()");
        } else {
            System.out.println("These persons are not identical using equals()");
        }
        
        // Test equality between person1 and its copy person3
        if(person1.equals(person3)) {
            System.out.println("These persons are identical using equals()");
        } else {
            System.out.println("These persons are not identical using equals()");
        }
        System.out.println();
        
        // Print string representations of the Person objects
        System.out.println(person1);           // Implicit call to toString()
        System.out.println(person2.toString());// Explicit call to toString()
        System.out.println(person3); 
        System.out.println();
        
        // --- Start of Assignment 3 Output ---
        System.out.println("Start of Assignment 3 Output: ");
        System.out.println();
        
        // Demonstrate walking functionality
        person1.walk();
        System.out.println("    Person 1 is walking: " + person1.isWalking());
        System.out.println();
        
        // Demonstrate running functionality
        person1.run();
        System.out.println("    Person 1 is running: " + person1.isRunning());
        System.out.println();
        
        // Demonstrate walking again after running
        person1.walk();
        System.out.println("    Person 1 is running: " + person1.isRunning());
        System.out.println();
        
        // --- Sorting example without age ---
        Person[] persons1 = new Person[6];
        persons1[0] = new Person("Anthony", "Lewis");
        persons1[1] = new Person("Glynis", "Lewis");
        persons1[2] = new Person("Stephen", "Lewis");
        persons1[3] = new Person("Brianna", "Reha");
        persons1[4] = new Person("Mary", "Magdelaine");
        persons1[5] = new Person("Mark", "Foster");
        
        System.out.println("Sorting persons before adding age to a person:");
        System.out.println();
        
        Arrays.sort(persons1);   // Sort array using Comparable implementation
        
        // Print sorted array of persons
        for(int x = 0; x < 6; ++x) {
            System.out.println(persons1[x]);
        }
        System.out.println();
        
        // --- Sorting example with age included ---
        Person[] persons2 = new Person[7];
        persons2[0] = new Person("Anthony", "Lewis", 34);
        persons2[1] = new Person("Glynis", "Lewis", 56);
        persons2[2] = new Person("Stephen", "Lewis", 57);
        persons2[3] = new Person("Stephen", "Lewis", 35);
        persons2[4] = new Person("Brianna", "Reha", 68);
        persons2[5] = new Person("Mary", "Magdelaine", 47);
        persons2[6] = new Person("Mark", "Foster", 18);
        
        System.out.println("Sorting persons after adding age to a person:");
        System.out.println();
        
        Arrays.sort(persons2);   // Sort array using Comparable implementation (last → first → age)
        
        // Print sorted array of persons with age
        for(int x = 0; x < 6; ++x) {
            System.out.println(persons2[x]);
        }
        System.out.println();
    }
}