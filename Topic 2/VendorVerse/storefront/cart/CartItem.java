package storefront.cart;

import storefront.products.*;

public class CartItem implements Comparable<CartItem>{
	private CombatGear product;
    private int quantity;

    public CartItem(CombatGear product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public CombatGear getProduct() { 
    	return product; 
    }
    
    public int getQuantity() { 
    	return quantity; 
    }
    
    public void setQuantity(int quantity) { 
    	this.quantity = quantity; 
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
        return String.format("%s: %s - $%d (%d in cart)", product.getName(), product.getDescription(), product.getPrice(), this.quantity);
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
    public int compareTo(CartItem other) {
        return this.product.getName().compareToIgnoreCase(other.getProduct().getName());
    }
}
