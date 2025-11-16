package app;

/**
 * The Person class represents a simple person with a first name and last name.
 * It provides constructors for creating a person with no initial data, with
 * specified names, or by copying another Person object. The class also overrides
 * equals() for comparing two Person objects and toString() for generating a
 * human-readable string representation.
 */
public class Person {
    // First name of the person
    private String firstName;
    
    // Last name of the person
    private String lastName;
    
    /**
     * Default constructor for Person.
     * No initialization is performed; firstName and lastName will be null.
     */
    public Person() {
        // No initialization required
    }
    
    /**
     * Parameterized constructor for creating a Person with specified names.
     *
     * @param firstName The first name of the person
     * @param lastName  The last name of the person
     */
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    /**
     * Copy constructor for creating a new Person with the same data as another.
     *
     * @param person The Person object to copy
     */
    public Person(Person person) {
        this.firstName = person.getFirstName();
        this.lastName = person.getLastName();
    }
    
    /**
     * Getter for the first name.
     *
     * @return The first name of the person
     */
    public String getFirstName() {
        return this.firstName;
    }
    
    /**
     * Getter for the last name.
     *
     * @return The last name of the person
     */
    public String getLastName() {
        return this.lastName;
    }
    
    /**
     * Overrides Object.equals() to compare two Person objects.
     * Two Person objects are considered equal if they have the same first
     * and last names.
     *
     * @param other The object to compare with
     * @return True if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other == this) {
            System.out.println("I am here in other == this");
            return true;
        }
        
        if (other == null) {
            System.out.println("I am here in other == null");
            return false;
        }
        
        if (getClass() != other.getClass()) {
            System.out.println("I am here in getClass() != other.getClass()");
            return false;
        }
        
        // Cast other object to Person after confirming class match
        Person person = (Person) other;
        
        // Compare firstName and lastName for equality
        return (this.firstName == person.firstName && this.lastName == person.lastName);
    }
    
    /**
     * Overrides Object.toString() to provide a human-readable representation
     * of the Person object, including the class type and full name.
     *
     * @return A string representing the Person object
     */
    @Override
    public String toString() {
        return "My class is " + getClass() + " " + this.firstName + " " + this.lastName;
    }
}