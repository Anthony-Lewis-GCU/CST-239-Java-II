package storefront.cart;

import storefront.inventory.InventoryManager;
import storefront.products.*;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
	private List<CartItem> cartItems;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
    } 

    public enum AddResult {
        NOT_FOUND,
        OUT_OF_STOCK,
        TOO_MANY,
        UPDATED_EXISTING,
        ADDED_NEW
    } 
    
    public enum RemoveResult {
        NOT_FOUND,
        TOO_MANY,
        REMOVED_PARTIAL,
        REMOVED_ALL
    }
    
    public AddResult addToCart(CombatGear product, int addQuantity, InventoryManager inventory) {
        if (product == null) {
            return AddResult.NOT_FOUND;
        }

        if (product.getStoreQuantity() <= 0) {
            return AddResult.OUT_OF_STOCK; 
        }

        if (addQuantity > product.getStoreQuantity()) {
            return AddResult.TOO_MANY;
        }

        // Check if product is already in the cart
        for (CartItem item : cartItems) {
            if (item.getProduct().equals(product)) {
                item.setQuantity(item.getQuantity() + addQuantity);
                inventory.updateStoreQuantity(product, product.getStoreQuantity() - addQuantity);
                return AddResult.UPDATED_EXISTING;
            }
        }

        // Add new item
        CartItem newItem = new CartItem(product, addQuantity);
        cartItems.add(newItem);
        inventory.updateStoreQuantity(product, product.getStoreQuantity() - addQuantity);

        return AddResult.ADDED_NEW;
    }
    
    public RemoveResult removeFromCart(CartItem itemToRemove, int quantityRemoved, InventoryManager inventory) {
        if (itemToRemove == null) {
            return RemoveResult.NOT_FOUND;
        }
  
        CombatGear product = itemToRemove.getProduct();

        if (quantityRemoved > itemToRemove.getQuantity()) {
            return RemoveResult.TOO_MANY; 
        }

        // Reduce the quantity in the cart
        itemToRemove.setQuantity(itemToRemove.getQuantity() - quantityRemoved);

        // Remove the item if quantity drops to 0
        if (itemToRemove.getQuantity() == 0) {
            cartItems.remove(itemToRemove);
            inventory.updateStoreQuantity(product, product.getStoreQuantity() + quantityRemoved);
            return RemoveResult.REMOVED_ALL;
        } else {
            inventory.updateStoreQuantity(product, product.getStoreQuantity() + quantityRemoved);
            return RemoveResult.REMOVED_PARTIAL;
        }
    }

    
    public List<CartItem> viewCart() {
        List<CartItem> items = retrieveCart();
        if (items.isEmpty()) {
            return null;
        } else { 
            return items;
        }
    }
    
    // View all items in the cart
    public List<CartItem> retrieveCart() {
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
 
    public String emptyCartToInventory(InventoryManager inventory) {
    	for (CartItem item : new ArrayList<>(cartItems)) {
    		removeFromCart(item, item.getQuantity(), inventory);
        }
         
    	if(cartItems.isEmpty()) {
    		return "Cart has been cleared and all items returned to inventory.";
    	}
    	
    	return "Failed to empty cart.. ";
        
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
    
    /** * Performs checkout by calculating the total cost of items in the cart, * displaying the total, and clearing the cart afterward. * * @param cart The user's shopping cart */ 
    public String checkout() { 
    	int total = calculateTotal(); 
    	clearCartAfterSale();
    	
    	return "\nTotal cost: $" + total + "\nThank you for your purchase!";
    	 
    }
    
 
    private void clearCartAfterSale() {
        cartItems.clear();
    }
}
