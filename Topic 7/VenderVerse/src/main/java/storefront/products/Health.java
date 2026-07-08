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
package main.java.storefront.products;

/**
 * The Health class models a product that restores health points to the player.
 * It extends CombatGear and introduces an additional attribute for health points.
 * This class provides methods for accessing and modifying health points and overrides
 * the toString method to include this detail.
 */
public class Health extends CombatGear {

    // Field representing how many health points this item restores
    private int healthPoints;
    private int recoverySpeed;

    /**
	 *   No args constructor for Jackson..
	 */
    public Health() {
		super("", "", 0, 0);  
	}
    
    /**
     * Constructs a Health object with the specified details.
     *
     * @param name         the name of the health item
     * @param description  a brief description of the item
     * @param price        the price of the item in dollars
     * @param quantity     the available quantity in stock
     * @param healthPoints the amount of health points this item restores
     * @param recoverySpeed the amount of health points (in percentages) restored per second
     */
    public Health(String name, String description, int price, int quantity, int healthPoints, int recoverySpeed) {
        super(name, description, price, quantity);
        this.healthPoints = healthPoints;
        
        // Healing percentage per second 10, 25, 50, or 100
        // The percentage is relative to the number of health points being restored
        this.recoverySpeed = recoverySpeed;    
        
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
     * Returns the recovery speed of this health item.
     * <p>
     * Recovery speed represents how quickly the item restores health during use.
     * </p>
     * 
     * @return Current recovery speed value
     */
    public int getRecoverySpeed() {
        // Simply return the stored recovery speed value
        return recoverySpeed;
    }

    /**
     * Sets the recovery speed of this health item.
     * <p>
     * There are no explicit limits on the value here, but in practice it should
     * be a positive integer representing the rate of health recovery.
     * </p>
     * 
     * @param recoverySpeed The new recovery speed value to set
     */
    public void setRecoverySpeed(int recoverySpeed) {
        // Directly assign the provided recovery speed
        this.recoverySpeed = recoverySpeed;
    }

    /**
     * Returns a string representation of the health item, including its base details
     * and health points.
     *
     * @return formatted health item details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" [Health Points: %d] [Recovery Speed: %d%% Per Second]", healthPoints, recoverySpeed);
    }
}