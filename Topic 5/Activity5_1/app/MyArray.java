package app;

/**
 * A utility class that provides operations for working with arrays.
 * <p>
 * This class demonstrates the use of Java generics by including a method
 * capable of printing arrays of any reference type.
 */
public class MyArray {
	 /**
     * Default no-argument constructor.
     * <p>
     * Creates a new {@code MyArray} instance. This constructor does not
     * perform any initialization logic, but allows explicit instantiation
     * of the class and future extensibility if setup behavior is added later.
     */
    public MyArray() {
        // No initialization required at this time
    }
	
    /**
     * Prints the contents of the specified array to the standard output.
     * <p>
     * This is a generic method that accepts an array of any element type
     * and prints each element on a separate line.
     *
     * @param <E>   the type of the array elements
     * @param array the array to print
     * @throws NullPointerException if the provided array is {@code null}
     */
    public <E> void printArray(E[] array) {
        // Iterate through each element using an enhanced for-loop
        for (E element : array) {
            // Output the current element to the console
            System.out.println(element);
        }
    }

    /**
     * Demonstrates the {@link #printArray(Object[])} method by printing
     * integer, double, and character arrays.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // Define an Integer array with sample values
        Integer[] intArray = {1, 2, 3};

        // Define a Double array with sample values
        Double[] doubleArray = {1.1, 2.2, 3.3};

        // Define a Character array with sample values
        Character[] charArray = {'A', 'B', 'C'};

        // Create an instance of MyArray to call the generic print method
        MyArray myArrayPrinter = new MyArray();

        // Print the Integer array contents
        System.out.println("Integer Array contains: ");
        myArrayPrinter.printArray(intArray);

        // Print the Double array contents
        System.out.println("\nDouble Array contains: ");
        myArrayPrinter.printArray(doubleArray);

        // Print the Character array contents
        System.out.println("\nCharacter Array contains: ");
        myArrayPrinter.printArray(charArray);
    }
}