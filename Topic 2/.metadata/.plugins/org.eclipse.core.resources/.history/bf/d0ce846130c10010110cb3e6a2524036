package storefront.cart;

import storefront.products.*;
//import storefront.cart.CartItem;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
	private List<CartItem> cartItems;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }
 
    // Add a product to the cart
    public void addToCart(CombatGear product, int addQuantity) { 
    	 // check if product is already in the cart
        for (CartItem item : cartItems) {
            if (item.getProduct().equals(product)) {
                // if found, just increase the quantity
                item.setQuantity(item.getQuantity() + addQuantity);
                return; 
            }
        }
 
        // if not found, create a new CartItem and add it
        CartItem newItem = new CartItem(product, addQuantity);
        cartItems.add(newItem);
    }  

    // Remove a product from the cart
    public boolean removeFromCart(CartItem itemToRemove, int quantityRemoved) {
    	for (CartItem item : cartItems) {
            if (item.getProduct().equals(itemToRemove.getProduct())) {
                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - quantityRemoved);
                } else {
                    cartItems.remove(item);
                }
                 
                return true;
            }
        }
    	
        return false;
    }
    
    public boolean removeByProductName(String productName) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equalsIgnoreCase(productName)) {
                cartItems.remove(item);
                return true; // removed successfully
            }
        }
        
        return false; // not found
    }

    // View all items in the cart
    public List<CartItem> viewCart() {
        return new ArrayList<>(cartItems); // return a copy for safety
    }

    // Calculate total cost of items in the cart
    public int calculateTotal() {
        int total = 0;
        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        
        return total;
    }
    
    // Update quantity of a product in inventory
    public void updateCartQuantity(CartItem product, int newQty) {
        product.setQuantity(newQty);
    }

    // Optional: clear the cart
    public void clearCart() {
        cartItems.clear();
    }
     
 // Find a product by name 
    public CartItem findCartItemByName(String name) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equalsIgnoreCase(name)) {
                return item;
            } 
        } 
        
        return null; // Item not found
    }
}
