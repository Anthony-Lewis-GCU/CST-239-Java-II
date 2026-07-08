package storefront.products;

/**
* Represents a Sword weapon, a specific type of Weapon.
* This class inherits all properties and behaviors from Weapon.
*/
public class Sword extends Weapon {

 /**
  * Constructs a Sword object with the specified details.
  *
  * @param name        the name of the sword
  * @param description a brief description of the sword
  * @param price       the price of the sword in dollars
  * @param quantity    the available quantity in stock
  * @param attackPower the attack power rating of the sword
  */
 public Sword(String name, String description, int price, int quantity, int attackPower) {
     	super(name, description, price, quantity, attackPower);
 	}
}