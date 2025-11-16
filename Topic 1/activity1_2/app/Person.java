package app;

/**
 * The {@code Person} class models a person with common attributes such as
 * name, age, gender, and weight. It provides standard accessor and mutator
 * methods (getters and setters) for encapsulated data, as well as simple
 * behavior methods that simulate actions such as walking, running, and
 * celebrating a birthday.
 *
 * This class also contains a demonstration {@code main()} method that
 * showcases creating a {@code Person} object and invoking its methods.
 *
 */
public class Person {

    // -------------------- FIELDS --------------------

    /** The person's name. */
    private String name;

    /** The person's age in years. */
    private int age;

    /** The person's gender identity. */
    private String gender;

    /** The person's weight in pounds. */
    private float weight;

    // -------------------- CONSTRUCTOR --------------------

    /**
     * Constructs a new {@code Person} object with the specified details.
     *
     * @param name   The person's name.
     * @param age    The person's age.
     * @param gender The person's gender.
     * @param weight The person's weight.
     */
    public Person(String name, int age, String gender, float weight) {
        super(); // Calls Object constructor (optional here)
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.weight = weight;
    }

    // -------------------- GETTERS --------------------

    /**
     * Gets the person's name.
     *
     * @return The name of the person.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the person's age.
     *
     * @return The age of the person.
     */
    public int getAge() {
        return age;
    }

    /**
     * Gets the person's gender.
     *
     * @return The gender of the person.
     */
    public String getGender() {
        return gender;
    }

    /**
     * Gets the person's weight.
     *
     * @return The weight of the person.
     */
    public float getWeight() {
        return weight;
    }

    // -------------------- SETTERS --------------------

    /**
     * Updates the person's name.
     *
     * @param name The new name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the person's age.
     *
     * @param age The new age to set.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Updates the person's gender.
     *
     * @param gender The new gender to set.
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Updates the person's weight.
     *
     * @param weight The new weight to set.
     */
    public void setWeight(float weight) {
        this.weight = weight;
    }

    // -------------------- ACTION METHODS --------------------

    /**
     * Introduces the person by printing their details to the console.
     */
    public void introducePerson() {
        System.out.println("    Name: " + this.getName());
        System.out.println("    Age: " + this.getAge());
        System.out.println("    Gender: " + this.getGender());
        System.out.println("    Weight: " + this.getWeight());
        System.out.println("");
    }

    /**
     * Simulates the person walking by printing a message.
     */
    public void walk() {
        System.out.println("    I am walking!");
    }

    /**
     * Simulates the person running by printing a message.
     */
    public void run() {
        System.out.println("    I am running!");
    }

    /**
     * Simulates celebrating a birthday by incrementing the person's age
     * and returning a birthday message.
     *
     * @return A personalized birthday message including the new age.
     */
    public String celebrateBirthday() {
        int newAge = this.getAge() + 1; // Use getter for consistency
        setAge(newAge); // Update age using setter
        return "    Happy Birthday, " + this.getName() + "! Feeling any older now that you're " + newAge + "?";
    }

    // -------------------- MAIN METHOD --------------------

    /**
     * Main method to demonstrate the functionality of the {@code Person} class.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {

        // Create a Person instance
        Person self = new Person("Anthony S. Lewis", 34, "Male", 325.5f);

        // Introduce the person
        System.out.println("Introduction: ");
        System.out.println("");
        self.introducePerson();

        // Simulate actions
        System.out.println("Actions taken:");
        System.out.println("");
        self.walk();
        self.run();
        System.out.println("");

        // Celebrate birthday and show updated age
        System.out.println("Celebrating birthday:");
        System.out.println("");
        System.out.println(self.celebrateBirthday());
        System.out.println("");

        // Confirm the age was updated
        System.out.println("Confirming updated information:");
        System.out.println("");
        self.introducePerson();
        System.out.println("");
    }
}