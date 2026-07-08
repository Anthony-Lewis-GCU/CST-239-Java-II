package storefront.inventory;

import storefront.products.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryManager {
	private List<CombatGear> products;

    public InventoryManager() {
        products = new ArrayList<>();
        initializeInventory();
    }

    /**
     * Populates the InventoryManager with sample CombatGear items.
     * 
     * @param inventory The inventory manager to populate
     */
    private void initializeInventory() {
    	addProduct(new Sword("Excalibur", "Legendary Sword", 100, 1, 50));
        addProduct(new Bow("Longbow", "Range Weapon", 75, 2, 30));
        addProduct(new Health("Potion", "Restores health", 10, 10, 20));
        addProduct(new Shield("Iron Shield", "Strong defense", 50, 2, 25));
        addProduct(new Helmet("Steel Helmet", "Protects the head", 30, 5, 15));
        sortByName();        
    }

    
    // Add a product to inventory
    public void addProduct(CombatGear product) {
        products.add(product);
        sortByName();
    }

    // Remove a product from inventory
    public void removeProduct(CombatGear product) {
        products.remove(product);
    }

    /**
     * Displays all available products currently in the inventory.
     * 
     * @param inventory The inventory manager containing available products
     */
    public List<CombatGear> viewProducts() {
        List<CombatGear> productsDisplayed = getProductList();
        if(productsDisplayed == null) {
        	return null;
        } else {
        	return productsDisplayed;
        }
    }
    
    // Get the full product list
    public List<CombatGear> getProductList() {
        return new ArrayList<>(products); // return a copy to prevent external modification
    }

    // Find a product by name
    public CombatGear findProductByName(String name) {
        for (CombatGear product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        
        return null; // not found
    }

    // Update quantity of a product in inventory
    public void updateStoreQuantity(CombatGear product, int newQty) {
        product.setStoreQuantity(newQty);
    }

    // Optional: sort by natural order (e.g., by name if compareTo implemented)
    public void sortByName() {
        Collections.sort(products);
    }
}
