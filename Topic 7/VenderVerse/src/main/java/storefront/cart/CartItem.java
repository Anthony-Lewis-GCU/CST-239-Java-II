package main.java.storefront.cart;

import java.util.Comparator;

import main.java.storefront.products.*;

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
    
    @Override
    public int compareTo(CartItem other) {
        // Compare product names (case-insensitive)
        int nameComparison = this.product.getName()
                .compareToIgnoreCase(other.product.getName());

        if (nameComparison != 0) {
            return nameComparison; // ascending by name
        }

        // If names match, compare by product price
        return Integer.compare(this.product.getPrice(), other.product.getPrice());
    }

    // Descending comparator
    public static final Comparator<CartItem> DESCENDING =
            (a, b) -> b.compareTo(a);
}