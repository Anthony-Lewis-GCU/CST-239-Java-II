package app;

/**
 * The Gun class represents a specific type of Weapon.
 * It extends the abstract Weapon class and provides concrete implementations
 * for firing the gun and activating it.
 */
public class Gun extends Weapon {

	/**
	 * Default constructor for Weapon.
	 * No special initialization is required.
	 */
	public Gun() {
	    // No initialization needed
	}
	
	/**
     * Overrides the fireWeapon(int) method from Weapon.
     * Prints a message indicating the gun is fired with the specified power.
     *
     * @param power The power level of the gun's attack
     */
    @Override
    public void fireWeapon(int power) {
        System.out.println("In Gun.fireWeapon() with a power of " + power);
    }
    
    /**
     * Overloaded version of fireWeapon() with no parameters.
     * Demonstrates method overloading and calls the superclass method
     * with a default power of 10.
     */
    public void fireWeapon() {
        System.out.println("In overloaded Gun.fireWeapon()");
        super.fireWeapon(10); // Calls Weapon.fireWeapon(int) with default power
    }

    /**
     * Implements the abstract activate() method from Weapon.
     * Prints a message indicating whether the gun is being activated or deactivated.
     *
     * @param enable True to activate the gun, false to deactivate
     */
    @Override
    public void activate(boolean enable) {
        System.out.println("In the Gun.activate() with an enable of " + enable);     
    }
}