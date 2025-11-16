package storefront.inventory;

import storefront.products.CombatGear;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryManager {
	private List<CombatGear> products;

    public InventoryManager() {
        products = new ArrayList<>();
    }

    // Add a product to inventory
    public void addProduct(CombatGear product) {
        products.add(product);
    }

    // Remove a product from inventory
    public void removeProduct(CombatGear product) {
        products.remove(product);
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
