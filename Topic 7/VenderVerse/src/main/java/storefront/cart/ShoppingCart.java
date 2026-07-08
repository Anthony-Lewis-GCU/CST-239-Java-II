package main.java.storefront.cart;

import main.java.storefront.inventory.InventoryManager;
import main.java.storefront.products.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a shopping cart for storing CombatGear items temporarily before purchase.
 * <p>
 * Supports adding/removing items, viewing the cart, calculating totals, and performing checkout.
 * Updates inventory quantities accordingly when items are added or removed.
 * </p>
 */
public class ShoppingCart {

    /** List of items currently in the cart */
    private List<CartItem> cartItems;

    /**
     * Default constructor.
     * Initializes an empty shopping cart.
     */
    public ShoppingCart() {
        cartItems = new ArrayList<>();
    } 

    /**
     * Enum representing possible results of adding an item to the cart.
     */
    public enum AddResult {
        /** Product does not exist */
        NOT_FOUND,
        
        /** Product exists but store quantity is 0 */
        OUT_OF_STOCK,
        
        /** Requested quantity exceeds store quantity */
        TOO_MANY,
        
        /** Product already in cart; quantity updated */
        UPDATED_EXISTING,
        
        /** Product newly added to cart */
        ADDED_NEW
    }

    /**
     * Enum representing possible results of removing an item from the cart.
     */
    public enum RemoveResult {
        /** Product not found in cart */
        NOT_FOUND,
        
        /** Requested removal quantity exceeds cart quantity */
        TOO_MANY,
        
        /** Some quantity removed, item remains in cart */
        REMOVED_PARTIAL,
        
        /** All quantity removed; item deleted from cart */
        REMOVED_ALL
    }

    /**
     * Adds a product to the cart.
     * <p>
     * Updates inventory quantity as items are added. Handles
     * situations where product is out of stock or already exists in the cart.
     * </p>
     *
     * @param product The product to add
     * @param addQuantity Number of items to add
     * @param inventory InventoryManager to update store quantities
     * @return Result of the add operation
     */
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

        // Add new item to cart
        CartItem newItem = new CartItem(product, addQuantity);
        cartItems.add(newItem);
        inventory.updateStoreQuantity(product, product.getStoreQuantity() - addQuantity);

        return AddResult.ADDED_NEW;
    }
    
    /**
     * Removes a specified quantity of a product from the cart.
     * 
     * Updates inventory quantities accordingly and removes the item if quantity drops to 0.
     *
     * @param itemToRemove CartItem to remove from the cart
     * @param quantityRemoved Number of items to remove
     * @param inventory InventoryManager to update store quantities
     * @return Result of the removal operation
     */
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

        // Remove the item entirely if quantity is zero
        if (itemToRemove.getQuantity() == 0) {
            cartItems.remove(itemToRemove);
            inventory.updateStoreQuantity(product, product.getStoreQuantity() + quantityRemoved);
            return RemoveResult.REMOVED_ALL;
        } else {
            // Partial removal
            inventory.updateStoreQuantity(product, product.getStoreQuantity() + quantityRemoved);
            return RemoveResult.REMOVED_PARTIAL;
        }
    }

    /**
     * Returns the list of items in the cart.
     * <p>
     * Returns null if the cart is empty.
     * </p>
     *
     * @return List of CartItem objects or null if empty 
     */
    public List<CartItem> viewCart() {
        List<CartItem> items = retrieveCart();
        if (items.isEmpty()) {
            return null;
        } else { 
            return items;
        }
    }
    
    /**
     * Retrieves a copy of the cart items.
     * <p>
     * Returns a new list to prevent external modification of internal cart.
     * </p>
     *
     * @return Copy of cart items
     */
    public List<CartItem> retrieveCart() {
        return new ArrayList<>(cartItems);
    }

    /**
     * Calculates the total cost of all items in the cart.
     *
     * @return Total price of items
     */
    public int calculateTotal() {
        int total = 0;
        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }
 
    /**
     * Empties the cart and returns all items to the inventory.
     *
     * @param inventory InventoryManager to update quantities
     * @return Message indicating success or failure
     */
    public String emptyCartToInventory(InventoryManager inventory) {
        for (CartItem item : new ArrayList<>(cartItems)) {
            removeFromCart(item, item.getQuantity(), inventory);
        }

        if(cartItems.isEmpty()) {
            return "Cart has been cleared and all items returned to inventory.";
        }

        return "Failed to empty cart.. ";
    }
     
    /**
     * Finds a CartItem by product name.
     *
     * @param name Name of the product to find
     * @return The CartItem if found, otherwise null
     */
    public CartItem findCartItemByName(String name) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equalsIgnoreCase(name)) {
                return item;
            } 
        } 
        return null;
    }
    
    /**
     * Performs checkout: calculates total, clears cart, removes sold-out products from inventory, 
     * and saves updated inventory to JSON.
     *
     * @param inventory InventoryManager to update after checkout
     * @return Summary message of total cost and confirmation
     */
    public String checkout(InventoryManager inventory) { 
        int total = calculateTotal(); 
        clearCartAfterSale();

        // Remove items from inventory that are now sold out
        inventory.removeSoldOutProducts();

        // Save current state of inventory to JSON
        inventory.saveInventory();

        return "\nTotal cost: $" + total + "\nThank you for your purchase!";
    } 
    
    /**
     * Clears the cart after a sale.
     * 
     * Internal method used during checkout to remove all items.
     * 
     */
    private void clearCartAfterSale() {
        cartItems.clear();
    } 
    
    /**
     * Sorts the inventory in ascending order:
     * Name (A–Z), then price (low–high).
     */
    public void sortAscending() {
        Collections.sort(cartItems); 
    }

    /**
     * Sorts the inventory in descending order:
     * Name (Z–A), then price (high–low).
     */
    public void sortDescending() {
        cartItems.sort(CartItem.DESCENDING);
    }
} 
