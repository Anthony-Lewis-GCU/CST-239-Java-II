package app;

/**
 * The Weapon class represents a generic weapon in the game.
 * It is declared as abstract because specific types of weapons
 * will provide their own implementation of the activate() method.
 */
public abstract class Weapon {

	/**
	 * Default constructor for Weapon.
	 * No special initialization is required.
	 */
	public Weapon() {
	    // No initialization needed
	}
	
	/**
     * Simulates firing the weapon with a specified power level.
     * This method is already implemented and can be used or overridden
     * by subclasses if needed.
     *
     * @param power The strength or intensity of the weapon's attack
     */
    public void fireWeapon(int power) {
        System.out.println("In Weapon.fireWeapon() with a power of " + power);
    }
    
    /**
     * Activates or deactivates the weapon.
     * Must be implemented by all concrete subclasses to define
     * what "activation" means for that specific weapon.
     *
     * @param enable True to activate the weapon, false to deactivate
     */
    public abstract void activate(boolean enable);
}