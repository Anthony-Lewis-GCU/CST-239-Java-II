/**
 * Package: storefront.products
 * 
 * This package contains classes representing products available in the storefront.
 * These classes define product attributes, behaviors, and comparison logic for 
 * sorting and displaying items in the application.
 * 
 * Class: CombatGear
 * 
 * Represents a combat gear product in the storefront. Each CombatGear object 
 * includes details such as name, description, price, and quantity. This class 
 * implements Comparable to allow sorting by product name in alphabetical order.
 */
package storefront.products;

/**
 * The CombatGear class models a product item categorized as combat gear.
 * It provides attributes for name, description, price, and quantity, along 
 * with methods for accessing and modifying these attributes. It also includes 
 * functionality for comparing products by name and displaying product details.
 */
public class CombatGear implements Comparable<CombatGear> {

    // Fields representing product attributes
    private String name;
    private String description;
    private int price;
    private int storeQuantity;

    /**
     * Constructs a CombatGear object with the specified details.
     *
     * @param name        the name of the combat gear
     * @param description a brief description of the product
     * @param price       the price of the product in dollars
     * @param quantity    the available quantity in stock
     */
    public CombatGear(String name, String description, int price, int storeQuantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.storeQuantity = storeQuantity;
    }

    // -------------------- Getters and Setters --------------------

    /**
     * Gets the name of the combat gear.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the combat gear.
     *
     * @param name the new product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the combat gear.
     *
     * @return the product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the combat gear.
     *
     * @param description the new product description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the price of the combat gear.
     *
     * @return the product price
     */
    public int getPrice() {
        return price;
    }

    /**
     * Sets the price of the combat gear.
     *
     * @param price the new product price
     */
    public void setPrice(int price) {
        this.price = price;
    }

    /**
     * Gets the quantity of the combat gear in stock.
     *
     * @return the available quantity
     */
    public int getStoreQuantity() {
        return storeQuantity;
    }

    /**
     * Sets the quantity of the combat gear in stock.
     *
     * @param quantity the new available quantity
     */
    public void setStoreQuantity(int quantity) {
        this.storeQuantity = quantity;
    }
    
    
    // -------------------- Utility Methods --------------------

    /**
     * Returns a string representation of the combat gear, including its name,
     * description, price, and quantity.
     *
     * @return formatted product details
     */
    @Override
    public String toString() {
        return String.format("%s: %s - $%d (%d in stock)", name, description, (int) price, storeQuantity);
    }

    /**
     * Compares this CombatGear object to another based on the product name,
     * ignoring case sensitivity.
     *
     * @param other the other CombatGear to compare to
     * @return a negative integer, zero, or a positive integer as this object's
     *         name is less than, equal to, or greater than the specified object's name
     */
    @Override
    public int compareTo(CombatGear other) {
        return this.name.compareToIgnoreCase(other.name);
    }
}