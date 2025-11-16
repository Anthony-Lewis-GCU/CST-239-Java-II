package storefront.products;

/**
 * Represents a Bow weapon, a specific type of Weapon.
 * This class inherits all properties and behaviors from Weapon.
 */
public class Bow extends Weapon {

    /**
     * Constructs a Bow object with the specified details.
     *
     * @param name        the name of the bow
     * @param description a brief description of the bow
     * @param price       the price of the bow in dollars
     * @param quantity    the available quantity in stock
     * @param attackPower the attack power rating of the bow
     */
    public Bow(String name, String description, int price, int quantity, int attackPower) {
        super(name, description, price, quantity, attackPower);
    }
}