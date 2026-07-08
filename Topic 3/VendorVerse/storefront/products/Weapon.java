/**
 * Package: storefront.products
 * 
 * This package contains classes representing products available in the storefront.
 * These classes define product attributes, behaviors, and comparison logic for 
 * sorting and displaying items in the application.
 * 
 * Class: Weapon
 * 
 * Represents an abstract type of combat gear that includes an attack power attribute.
 * Weapon serves as a base class for specific weapon types such as Sword and Bow.
 */
package storefront.products;

/**
 * The Weapon class is an abstract extension of CombatGear that adds an attack power
 * attribute to represent the offensive capability of the weapon. It provides methods
 * for accessing and modifying attack power and overrides the toString method to include
 * this additional detail.
 */
public abstract class Weapon extends CombatGear  {

    // Field representing the weapon's attack power
    private int attackPower;

    /**
     * Constructs a Weapon object with the specified details.
     *
     * @param name        the name of the weapon
     * @param description a brief description of the weapon
     * @param price       the price of the weapon in dollars
     * @param quantity    the available quantity in stock
     * @param attackPower the attack power rating of the weapon
     */
    public Weapon(String name, String description, int price, int quantity, int attackPower) {
        super(name, description, price, quantity);
        this.attackPower = attackPower;
    }

    /**
     * Gets the attack power of the weapon.
     *
     * @return the attack power value
     */
    public int getAttackPower() {
        return attackPower;
    }

    /**
     * Sets the attack power of the weapon.
     *
     * @param attackPower the new attack power value
     */
    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    /**
     * Returns a string representation of the weapon, including its base details
     * and attack power.
     *
     * @return formatted weapon details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" [Attack Power: %d]", attackPower);
    }
}



