package app;

/**
 * The Game class demonstrates how to use different Weapon subclasses.
 * It creates instances of Bomb and Gun, activates them, and calls their
 * fireWeapon methods to show overriding and overloading in action.
 */
public class Game {

	/**
	 * Default constructor for Weapon.
	 * No special initialization is required.
	 */
	public Game() {
	    // No initialization needed
	}
	
	/**
	 * Entry point of the program. Creates weapon objects and shows how
	 * activation, overriding, and overloading work in the Bomb and Gun classes.
	 *
	 * @param args Command-line arguments (not used)
	 */
	public static void main(String[] args) {
        // Create instances of specific weapon types
        Bomb bomb = new Bomb();
        Gun  gun  = new Gun();
        
        // Activate the weapons using the concrete implementation of activate()
        // This shows how the abstract method in Weapon is implemented in subclasses
        gun.activate(true);   // Activates the gun
        bomb.activate(true);  // Activates the bomb
        
        // Call the fireWeapon(int) method using the base class parameter
        // Demonstrates method overriding: subclass versions are executed
        bomb.fireWeapon(10);  // Fires bomb with power 10
        gun.fireWeapon(5);    // Fires gun with power 5
        
        // Call the overloaded fireWeapon() methods with no parameters
        // Demonstrates method overloading in each subclass
        bomb.fireWeapon();    // Uses the overloaded Bomb.fireWeapon()
        gun.fireWeapon();     // Uses the overloaded Gun.fireWeapon(), also calls super.fireWeapon(10)
    }
}