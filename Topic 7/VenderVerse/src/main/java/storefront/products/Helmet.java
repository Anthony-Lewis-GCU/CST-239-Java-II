package main.java.storefront.products;

/**
 * Represents a Helmet armor, a specific type of Armor.
 * This class inherits all properties and behaviors from Armor.
 */
public class Helmet extends Armor {
	
	/**
	 * No args constructor for Jackson to facilitate JSON
	 * 
	 */
	public Helmet() {
		super("", "", 0, 0, 0);  
	}
    /**
     * Constructs a Helmet object with the specified details.
     *
     * @param name         the name of the helmet
     * @param description  a brief description of the helmet
     * @param price        the price of the helmet in dollars
     * @param quantity     the available quantity in stock
     * @param defensePower the defense power rating of the helmet
     */
    public Helmet(String name, String description, int price, int quantity, int defensePower) {
        super(name, description, price, quantity, defensePower);
    }
}
