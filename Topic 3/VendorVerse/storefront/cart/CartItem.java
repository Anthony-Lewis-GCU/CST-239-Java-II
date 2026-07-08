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
    
 
    @Override
    public String toString() {
        return String.format("$%d - %s (%d in cart)", product.getPrice(), product.getName(), this.quantity);
    }
    
    @Override
    public int compareTo(CartItem other) {
        int nameComparison = this.product.getName()
                .compareToIgnoreCase(other.getProduct().getName());

        if (nameComparison != 0) {
            return nameComparison;
        }
        
        return Integer.compare(
                this.product.getPrice(),
                other.getProduct().getPrice()
        );
    }
}
