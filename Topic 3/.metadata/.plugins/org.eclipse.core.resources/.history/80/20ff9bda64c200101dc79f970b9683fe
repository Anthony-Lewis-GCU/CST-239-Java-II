package app;

/**
 * The Test class demonstrates creating Person objects and testing
 * object identity and equality. It shows the difference between
 * using the '==' operator and the equals() method, and prints
 * out Person objects using the overridden toString() method.
 */
public class Test {

    /**
     * Default constructor for Test.
     */
    public Test() {
        // No initialization required
    }
    
    /**
     * Main method serves as the entry point for the program.
     * It creates several Person objects, tests equality, and prints
     * the results to the console.
     *
     * @param args Command-line arguments (not used)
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
        
        // Print string representations of the Person objects
        System.out.println(person1);           // Uses overridden toString()
        System.out.println(person2.toString());// Explicit call to toString()
        System.out.println(person3);           // Uses overridden toString()
    }
}