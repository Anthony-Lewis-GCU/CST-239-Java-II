/**
 * Package: storefront.products
 * 
 * This package contains classes representing products available in the storefront.
 * These classes define product attributes, behaviors, and comparison logic for 
 * sorting and displaying items in the application.
 * 
 * Class: Health
 * 
 * Represents a health-related item in the storefront that restores health points (HP).
 * This class extends CombatGear and adds an attribute for health restoration.
 */
package storefront.products;

/**
 * The Health class models a product that restores health points to the player.
 * It extends CombatGear and introduces an additional attribute for health points.
 * This class provides methods for accessing and modifying health points and overrides
 * the toString method to include this detail.
 */
public class Health extends CombatGear {

    // Field representing how many health points this item restores
    private int healthPoints;

    /**
     * Constructs a Health object with the specified details.
     *
     * @param name         the name of the health item
     * @param description  a brief description of the item
     * @param price        the price of the item in dollars
     * @param quantity     the available quantity in stock
     * @param healthPoints the amount of health points this item restores
     */
    public Health(String name, String description, int price, int quantity, int healthPoints) {
        super(name, description, price, quantity);
        this.healthPoints = healthPoints;
    }

    /**
     * Gets the health points restored by this item.
     *
     * @return the health points value
     */
    public int getHealthPoints() {
        return healthPoints;
    }

    /**
     * Sets the health points restored by this item.
     *
     * @param healthPoints the new health points value
     */
    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }

    /**
     * Returns a string representation of the health item, including its base details
     * and health points.
     *
     * @return formatted health item details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" [Health Points: %d]", healthPoints);
    }
}