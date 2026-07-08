package app;

/**
 * The WeaponInterface defines the standard behavior for all weapon types.
 * Any class implementing this interface must provide methods to activate
 * the weapon and to fire it, either with a default mode or with a specified power.
 */
public interface WeaponInterface {

    /**
     * Fires the weapon using a default power or mode.
     */
    void fireWeapon();

    /**
     * Fires the weapon with a specified power level.
     *
     * @param power The power or intensity at which the weapon is fired
     */
    void fireWeapon(int power);

    /**
     * Activates or deactivates the weapon.
     *
     * @param enable True to activate the weapon, false to deactivate
     */
    void activate(boolean enable);
}