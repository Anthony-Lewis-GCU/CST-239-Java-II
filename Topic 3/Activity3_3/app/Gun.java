package app;

/**
 * The Gun class represents a simple firearm that implements
 * the WeaponInterface. It provides methods to activate the weapon
 * and fire it with or without specifying a power level.
 */
public class Gun implements WeaponInterface {

    /**
     * Default constructor for Gun.
     * No special initialization is required.
     */
    public Gun() {
        // No initialization needed
    }
    
    /**
     * Fires the gun with a specified power level.
     *
     * @param power The power/intensity at which the gun is fired
     */
    @Override
    public void fireWeapon(int power) {
        System.out.println("In Gun.fireWeapon() with a power of " + power);
    }
    
    /**
     * Fires the gun using a default power or mode.
     */
    @Override
    public void fireWeapon() {
        System.out.println("In Gun.fireWeapon()");
    }

    /**
     * Activates or deactivates the gun.
     *
     * @param enable True to activate the gun, false to deactivate
     */
    @Override
    public void activate(boolean enable) {
        System.out.println("In the Gun.activate() with an enable of " + enable);    
    }
}