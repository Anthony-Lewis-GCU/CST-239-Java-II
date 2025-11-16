package app;

/**
 * The Person class represents a simple person with a first name, last name, 
 * and optionally an age. It implements the PersonInterface to allow 
 * walking and running actions, and implements Comparable to enable 
 * sorting by last name, first name, and age.
 */
public class Person implements PersonInterface, Comparable<Person> {
    // First name of the person
    private String firstName;
    
    // Last name of the person
    private String lastName;
    
    // Age of the person
    private int age;
    
    // Boolean value to indicate slow steady movement
    private boolean walking;
    
    // Boolean value to indicate fast and quick movement
    private boolean running;
    
    /**
     * Default constructor for Person.
     * No initialization is performed; firstName and lastName will be null,
     * and age will default to 0.
     */
    public Person() {
        // No initialization required
    }
    
    /**
     * Parameterized constructor for creating a Person with specified first name, last name, and age.
     *
     * @param firstName The first name of the person
     * @param lastName  The last name of the person
     * @param age       The age of the person
     */
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }
    
    /**
     * Overloaded constructor for creating a Person with specified first name and last name.
     * Age is not set and defaults to 0.
     *
     * @param firstName The first name of the person
     * @param lastName  The last name of the person
     */
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    /**
     * Copy constructor for creating a new Person with the same first name and last name as another.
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
     * Getter for the age.
     *
     * @return The age of the person
     */
    public int getAge() {
    	return this.age;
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
     * of the Person object, including the class type, full name, and age if assigned.
     *
     * @return A string representing the Person object
     */
    @Override
    public String toString() {
    	if(age > 0) {
    		return "My class is " + getClass() + " " + this.firstName + " " + this.lastName + ", AGE: " + this.age; 
    	} else {
    		return "My class is " + getClass() + " " + this.firstName + " " + this.lastName;
    	}
    }

    /**
     * Simulates walking behavior for the Person.
     * Sets walking to true and running to false, then prints a message.
     */
	@Override
	public void walk() {
		System.out.println("I am walking");
		walking = true;
		running = false;
	}

    /**
     * Simulates running behavior for the Person.
     * Sets running to true and prints a message.
     */
	@Override
	public void run() {
		System.out.println("I am running");
		running = true;
	}

    /**
     * Returns the current walking status of the Person.
     *
     * @return True if the person is walking, false otherwise
     */
	@Override
	public boolean isWalking() {
		return walking;
	}
	
    /**
     * Returns the current running status of the Person.
     *
     * @return True if the person is running, false otherwise
     */
	@Override
	public boolean isRunning() {
		return running;
	}
 
    /**
     * Compares this Person object to another for sorting purposes.
     * Sorting is done by last name, then first name, and finally by age
     * if both names are identical.
     *
     * @param person The Person object to compare against
     * @return A negative number, zero, or positive number if this Person
     *         is less than, equal to, or greater than the other Person
     */
	@Override
	public int compareTo(Person person) {

	    // 1. Compare last names
	    int value = this.lastName.compareTo(person.lastName);

	    if (value == 0) {
	        // 2. Last names same → compare first names
	        value = this.firstName.compareTo(person.firstName);

	        if (value == 0) {
	            // 3. First and last names both same → compare age
	            return Integer.compare(this.age, person.age); 
	        } else {
	            return value;
	        }

	    } else {
	        return value;
	    }
	}
}