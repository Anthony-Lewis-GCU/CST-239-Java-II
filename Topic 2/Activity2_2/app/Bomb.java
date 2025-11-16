package app;

/**
 * The Bomb class represents a specific type of Weapon.
 * It extends the abstract Weapon class and provides concrete implementations
 * for firing the bomb and activating it.
 */
public class Bomb extends Weapon {

    /**
	 * Default constructor for Bomb.
	 */
	public Bomb() {
		// No initialization required
	}
	
	/**
     * Overrides the fireWeapon(int) method from Weapon.
     * Prints a message indicating the bomb is fired with the specified power.
     *
     * @param power The power level of the bomb's attack
     */
    @Override
    public void fireWeapon(int power) {
        System.out.println("In Bomb.fireWeapon() with a power of " + power);
    }
    
    /**
     * Overloaded version of fireWeapon() with no parameters.
     * Demonstrates method overloading and calls the superclass method
     * with a default power of 10.
     */
    public void fireWeapon() {
        System.out.println("In overloaded Bomb.fireWeapon()");
        super.fireWeapon(10); // Calls Weapon.fireWeapon(int) with default power
    }

    /**
     * Implements the abstract activate() method from Weapon.
     * Prints a message indicating whether the bomb is being activated or deactivated.
     *
     * @param enable True to activate the bomb, false to deactivate
     */
    @Override
    public void activate(boolean enable) {
        System.out.println("In the Bomb.activate() with an enable of " + enable);
    }
}