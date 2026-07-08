package app;

/**
 * The Bomb class represents an explosive weapon that implements
 * the WeaponInterface. It provides methods to activate the bomb
 * and to detonate it, either with or without specifying a power level.
 */
public class Bomb implements WeaponInterface {

    /**
     * Default constructor for Bomb.
     * No special initialization is required.
     */
    public Bomb() {
        // No initialization required
    }
    
    /**
     * Fires the bomb with a specified power level.
     *
     * @param power The power/intensity at which the bomb is detonated
     */
    @Override
    public void fireWeapon(int power) {
        System.out.println("In Bomb.fireWeapon() with a power of " + power);
    }
    
    /**
     * Fires the bomb using a default power or mode.
     */
    @Override
    public void fireWeapon() {
        System.out.println("In Bomb.fireWeapon()");
    }

    /**
     * Activates or deactivates the bomb.
     *
     * @param enable True to activate the bomb, false to deactivate
     */
    @Override
    public void activate(boolean enable) {
        System.out.println("In the Bomb.activate() with an enable of " + enable);
    }
}