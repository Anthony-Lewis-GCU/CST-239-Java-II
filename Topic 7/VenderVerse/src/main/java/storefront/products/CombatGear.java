package main.java.storefront.products;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes;

import java.util.Comparator;



/**
 * Base class for all combat gear products, including weapons, armor, and health items.
 *
 * Implements Comparable for sorting by name (and price as a secondary criterion).
 * Configured with Jackson annotations to allow polymorphic serialization and deserialization.
 *
 */
@JsonTypeInfo(
     use = JsonTypeInfo.Id.NAME,           // Use a simple name to identify the type in JSON
     include = JsonTypeInfo.As.PROPERTY,   // Include a "type" property in the serialized JSON
     property = "type"                     // Name of the property used for type identification
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Sword.class, name = "sword"),
    @JsonSubTypes.Type(value = Bow.class, name = "bow"),
    @JsonSubTypes.Type(value = Shield.class, name = "shield"),
    @JsonSubTypes.Type(value = Helmet.class, name = "helmet"),
    @JsonSubTypes.Type(value = Health.class, name = "health")
})
public class CombatGear implements Comparable<CombatGear> {

    /** Name of the product */
    private String name;

    /** Description of the product */
    private String description;

    /** Price of the product in store currency */
    private int price;

    /** Quantity available in the store */
    private int storeQuantity;

    /**
     * Constructor to initialize a CombatGear item with all required fields.
     * 
     * @param name Name of the product
     * @param description Description of the product
     * @param price Price of the product
     * @param storeQuantity Quantity available in the store
     */
    public CombatGear(String name, String description, int price, int storeQuantity) {
        // Initialize fields with provided values
        this.name = name;
        this.description = description;
        this.price = price;
        this.storeQuantity = storeQuantity;
    }
    
    /**
     * Gets the name of the product.
     * 
     * @return Name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * 
     * @param name New name for the product
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the product.
     * 
     * @return Description of the product
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the product.
     * 
     * @param description New description for the product
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the price of the product.
     * 
     * @return Price of the product
     */
    public int getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     * 
     * @param price New price for the product
     */
    public void setPrice(int price) {
        this.price = price;
    }

    /**
     * Gets the current quantity of the product in the store.
     * 
     * @return Store quantity
     */
    public int getStoreQuantity() {
        return storeQuantity;
    }

    /**
     * Sets the store quantity of the product.
     * 
     * @param quantity New store quantity
     */
    public void setStoreQuantity(int quantity) {
        this.storeQuantity = quantity;
    }

    /**
     * Returns a formatted string representation of the product.
     *
     * Includes price, name, quantity in stock, and description.
     * 
     * 
     * @return Formatted string representing the product
     */
    @Override
    public String toString() {
        // Example output: "$100 - Excalibur (1 in stock) - Legendary Sword"
        return String.format("$%d - %s (%d in stock) - %s", 
                             this.getPrice(), 
                             this.getName(), 
                             this.getStoreQuantity(), 
                             this.getDescription()); 
    }

    /**
     * Compares this CombatGear item to another for sorting purposes.
     *
     * Primary comparison is by name (case-insensitive). If names are equal,
     * comparison falls back to price.
     *
     * 
     * @param other The other CombatGear to compare against
     * @return -1, 0, 1
     */
    @Override
    public int compareTo(CombatGear other) {
        int nameComparison = this.name.compareToIgnoreCase(other.name);
        if (nameComparison != 0) {
            return nameComparison; // ascending by name
        }
        return Integer.compare(this.price, other.price); // ascending by price
    }

    public static final Comparator<CombatGear> DESCENDING = (a, b) -> b.compareTo(a);
}
