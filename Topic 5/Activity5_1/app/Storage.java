package app;

/**
 * A generic container class used to store and retrieve a single value of any type.
 *
 * This class demonstrates the use of Java Generics by allowing callers to specify
 * the data type when creating a {@code Storage} instance. The stored value can then
 * be retrieved using {@link #getData()}.
 *
 * @param <T> the type of object to be stored
 */
public class Storage<T> {

    /** 
     * The data item being stored. 
     */
    private T data;

    /**
     * Default no-argument constructor.
     * 
     * Creates a new {@code Storage} instance with no initial data assigned.
     * The stored value may be set later using the appropriate setter or constructor.
     */
    public Storage() {
    	// No Assignments provided here it is merely for JavaDoc generation.
    }
    
    
    /**
     * Constructs a new {@code Storage} object with the given data.
     *
     * @param data the value to store; may be of any reference type
     */
    public Storage(T data) {
        // Assign the provided value to the internal storage field
        this.data = data;
    }

    /**
     * Returns the stored data.
     *
     * @return the currently stored value of type {@code T}
     */
    public T getData() {
        // Simply return the stored value
        return data;
    }

    /**
     * Entry point for demonstrating generic {@code Storage} usage.
     *
     * Creates two Storage objects—one storing a String and the other storing
     * an Integer—and prints their contents to the console.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {

        // Create a Storage object holding a String
        Storage<String> strStore = new Storage<>("Hello Generics!");
        System.out.println(strStore.getData());

        // Create a Storage object holding an Integer
        Storage<Integer> intStore = new Storage<>(42);
        System.out.println(intStore.getData());
    }
}