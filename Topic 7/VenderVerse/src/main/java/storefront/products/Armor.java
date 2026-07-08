/**
 * Package: storefront.products
 * 
 * This package contains classes representing products available in the storefront.
 * These classes define product attributes, behaviors, and comparison logic for 
 * sorting and displaying items in the application.
 * 
 * Class: Armor
 * 
 * Represents an abstract type of combat gear that includes a defense power attribute.
 * Armor serves as a base class for specific armor types such as Shield and Helmet.
 */
package main.java.storefront.products;

/**
 * The Armor class is an abstract extension of CombatGear that adds a defense power
 * attribute to represent the protective capability of the armor. It provides methods
 * for accessing and modifying defense power and overrides the toString method to include
 * this additional detail.
 */
public abstract class Armor extends CombatGear {

    // Field representing the armor's defense power
    private int defensePower;
    private int durability;
    
    /**
     * Constructs an Armor object with the specified details.
     *
     * @param name         the name of the armor
     * @param description  a brief description of the armor
     * @param price        the price of the armor in dollars
     * @param quantity     the available quantity in stock
     * @param defensePower the defense power rating of the armor
     */
    public Armor(String name, String description, int price, int quantity, int defensePower) {
        super(name, description, price, quantity);
        this.defensePower = defensePower;
        this.durability = 100;
    }
    
    /**
     * Returns the current durability of this item.
     * <p>
     * Durability represents the item's condition as a percentage (0-100).
     * </p>
     * 
     * @return Current durability value
     */
    public int getDurability() {
        // Simply return the stored durability value
        return durability;
    }

    /**
     * Sets the durability of this item.
     * <p>
     * Ensures durability is always within the valid range of 0 to 100.
     * If a value below 0 is provided, it is set to 0.
     * If a value above 100 is provided, it is set to 100.
     * Otherwise, the provided value is used as-is.
     * </p>
     * 
     * @param durability The new durability value to set
     */
    
    public void setDurability(int durability) {
        if (durability < 0) {
            // Prevent negative durability
            this.durability = 0;
        } else if (durability > 100) {
            // Cap durability at 100
            this.durability = 100;
        } else {
            // Valid value, assign directly
            this.durability = durability;
        }
    }

    /**
     * Gets the defense power of the armor.
     *
     * @return the defense power value
     */
    public int getDefensePower() {
        return defensePower;
    }

    /**
     * Sets the defense power of the armor.
     *
     * @param defensePower the new defense power value
     */
    public void setDefensePower(int defensePower) {
        this.defensePower = defensePower;
    }

    /**
     * Returns a string representation of the armor, including its base details
     * and defense power.
     *
     * @return formatted armor details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" [Defense Power: %d] [Durability: %d%%]", defensePower, durability);
    }
}
