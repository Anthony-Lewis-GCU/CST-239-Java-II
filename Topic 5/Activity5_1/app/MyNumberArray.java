package app;

/**
 * A utility class that provides operations specifically for arrays containing
 * numeric values.
 * <p>
 * This class uses a bounded generic method that restricts array elements
 * to subclasses of {@link Number}, ensuring only numeric types are accepted.
 */
public class MyNumberArray {
	/**
     * Default no-argument constructor.
     * <p>
     * Creates a new {@code MyNumberArray} instance. This constructor does not
     * perform any initialization logic, but it exists to allow explicit object
     * creation and future extensibility if setup behavior is added later.
     */
    public MyNumberArray() {
        // No initialization required at this time
    }
	
	
    /**
     * Prints the contents of the specified numeric array to the standard output.
     *
     * This method uses a bounded type parameter ({@code <E extends Number>})
     * which ensures that only arrays of numeric types—such as {@code Integer},
     * {@code Double}, or {@code Float}—can be passed to it.
     *
     * @param <E>   the type of numeric elements in the array
     * @param array the array of numbers to print
     * @throws NullPointerException if the provided array is {@code null}
     */
    public <E extends Number> void printArray(E[] array) {
        // Loop through each number in the array using an enhanced for-loop
        for (E number : array) {
            // Print the numeric value to the console
            System.out.println(number);
        }
    }

    /**
     * Demonstrates the {@link #printArray(Number[])} method by printing
     * arrays of various numeric types, such as Integer, Double, and Float.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // Define an Integer array with example values
        Integer[] intArray = {10, 20, 30};

        // Define a Double array with example values
        Double[] doubleArray = {1.5, 2.5, 3.5};

        // Define a Float array with example values
        Float[] floatArray = {0.0f, 1.0f, 2.5f};

        // Character[] would be invalid because Character does not extend Number

        // Create an instance of MyNumberArray to call the numeric print method
        MyNumberArray myNumberPrinter = new MyNumberArray();

        // Print the Integer array
        System.out.println("Integer Array contains: ");
        myNumberPrinter.printArray(intArray);

        // Print the Double array
        System.out.println("\nDouble Array contains: ");
        myNumberPrinter.printArray(doubleArray);

        // Print the Float array
        System.out.println("\nFloat Array contains: ");
        myNumberPrinter.printArray(floatArray);
    }
}
