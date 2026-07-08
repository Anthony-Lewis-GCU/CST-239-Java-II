package main.java.storefront.products;

/**
 * Represents a Shield armor, a specific type of Armor.
 * This class inherits all properties and behaviors from Armor.
 */
public class Shield extends Armor {
	/**
	 * No args constructor for Jackson to facilitate JSON
	 * 
	 */
	public Shield() {
		super("", "", 0, 0, 0);  
	}
	
    /**
     * Constructs a Shield object with the specified details.
     *
     * @param name         the name of the shield
     * @param description  a brief description of the shield
     * @param price        the price of the shield in dollars
     * @param quantity     the available quantity in stock
     * @param defensePower the defense power rating of the shield
     */
    public Shield(String name, String description, int price, int quantity, int defensePower) {
        super(name, description, price, quantity, defensePower);
    }
}