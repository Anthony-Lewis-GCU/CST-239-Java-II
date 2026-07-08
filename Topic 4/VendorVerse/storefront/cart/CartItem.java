package storefront.cart;

import storefront.products.*;

/**
 * Represents an item in a shopping cart.
 * <p>
 * Each CartItem contains a reference to a CombatGear product and the quantity
 * of that product in the cart. Implements Comparable to allow sorting by product name,
 * and then by price if names are identical.
 * </p>
 */
public class CartItem implements Comparable<CartItem> {

    /** The product represented by this cart item */
    private CombatGear product;

    /** Quantity of the product in the cart */
    private int quantity;

    /**
     * Constructor to create a new cart item.
     *
     * @param product  The CombatGear product to add
     * @param quantity The quantity of the product
     */
    public CartItem(CombatGear product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Returns the product associated with this cart item.
     *
     * @return The CombatGear product
     */
    public CombatGear getProduct() { 
        return product; 
    }
    
    /**
     * Returns the quantity of this product in the cart.
     *
     * @return Quantity in cart
     */
    public int getQuantity() { 
        return quantity; 
    }
    
    /**
     * Sets the quantity of this product in the cart.
     *
     * @param quantity New quantity to set
     */
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
    }
    
    /**
     * Returns a formatted string representation of the cart item.
     * <p>
     * Example: "$50 - Excalibur (2 in cart)"
     * </p>
     *
     * @return String describing the product and quantity
     */
    @Override
    public String toString() {
        return String.format("$%d - %s (%d in cart)", product.getPrice(), product.getName(), this.quantity);
    }
    
    /**
     * Compares this CartItem to another for sorting purposes.
     * <p>
     * Primary comparison is by product name (case-insensitive). 
     * If names are identical, comparison is by product price (ascending).
     * </p>
     *
     * @param other The other CartItem to compare with
     */
    @Override
    public int compareTo(CartItem other) {
        // Compare by product name first
        int nameComparison = this.product.getName()
                .compareToIgnoreCase(other.getProduct().getName());

        if (nameComparison != 0) {
            return nameComparison;
        }
        
        // If names are equal, compare by price
        return Integer.compare(
                this.product.getPrice(),
                other.getProduct().getPrice()
        );
    }
}