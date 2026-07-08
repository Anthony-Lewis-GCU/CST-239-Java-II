package main.java.storefront.inventory;

import main.java.storefront.database.JsonDB;
import main.java.storefront.products.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.io.File;

/**
 * Manages the inventory of combat gear products, including weapons, armor, and health items.
 * <p>
 * Provides functionality to load and save inventory from JSON files, add/remove products,
 * view products, and maintain default items if the inventory is empty or missing.
 * </p>
 */
public class InventoryManager {
    
    /** List of all products currently in the inventory */
    private List<CombatGear> products;

    /**
     * Default constructor for InventoryManager.
     * <p>
     * Initializes the inventory list and attempts to load existing inventory from JSON files.
     * If JSON files are missing or empty, the inventory is initialized with default items.
     * </p>
     */
    public InventoryManager() {
        // Print working directory for debugging where JSON files are loaded/saved
        System.out.println("Working directory: " + new File(".").getAbsolutePath());
        
        // Initialize internal products list
        products = new ArrayList<>();
        
        // Load inventory from JSON files or fallback to defaults
        loadInventory();  
    }

    /**
     * Initializes the inventory with a set of default CombatGear items.
     * <p>
     * This method is called if no JSON files are found or the inventory is empty.
     * Default items include swords, bows, shields, helmets, and health potions.
     * </p>
     */
    private void initializeInventory() {
        // Add default weapons
        addProduct(new Sword("Excalibur", "Legendary Sword", 100, 1, 50));
        addProduct(new Bow("Longbow", "Range Weapon", 75, 2, 30));
        
        // Add default health item
        addProduct(new Health("Potion", "Restores health", 10, 10, 20, 25));
        
        // Add default armor items
        addProduct(new Shield("Iron Shield", "Strong defense", 50, 2, 25));
        addProduct(new Helmet("Steel Helmet", "Protects the head", 30, 5, 15));
        
        // Sort products by name for consistency
        sortAscending();        
    }
    
    /**
     * Loads the inventory from JSON files.
     * <p>
     * If the files are missing or the loaded arrays are null/empty, the inventory
     * is initialized with default items. Otherwise, it populates the products list
     * with the items from the files.
     * </p>
     */
    public void loadInventory() {
        try {
            // Attempt to load arrays from JSON files
            Weapon[] weapons = JsonDB.loadWeapons("weapons.json");
            Armor[] armor = JsonDB.loadArmor("armor.json");
            Health[] health = JsonDB.loadHealthItems("health.json");

            // Check if all arrays are null or empty
            if((weapons == null || weapons.length == 0) &&
               (armor == null || armor.length == 0) &&
               (health == null || health.length == 0)) {
                
                // Nothing found in JSON, so reinitialize with default inventory
                System.out.println("No Items were found in the Inventory - Reinitializing Inventory with default Items...");
                initializeInventory();
            } else {
                // JSON files contain items, clear current products list
                products.clear();
                
                // Add all loaded weapons to inventory
                for (Weapon weapon : weapons) addProduct(weapon);
                
                // Add all loaded armor to inventory
                for (Armor armorItem : armor) addProduct(armorItem);
                
                // Add all loaded health items to inventory
                for (Health healthItem : health) addProduct(healthItem);
            }

        } catch (IOException e) {
            // If JSON files are missing or cannot be read, fallback to default inventory
            System.out.println("JSON files not found. Using default inventory.");
                 // e.printStackTrace(); // Uncomment for debugging JSON loading errors
            initializeInventory();  // Initialize inventory with default items
            saveInventory();        // Create JSON files for future use
        }
    
        // Ensure products are sorted after loading
        sortAscending(); 
    }

    /**
     * Saves the current inventory to JSON files.
     * <p>
     * Separates products into their respective categories (Weapon, Armor, Health)
     * and writes them to the corresponding JSON files.
     * </p>
     */
    public void saveInventory() {
        try {
            // Filter and collect weapons from products list
            List<Weapon> weapons = products.stream()
                                        .filter(p -> p instanceof Weapon)
                                        .map(p -> (Weapon) p)
                                        .collect(Collectors.toList());

            // Filter and collect armor from products list
            List<Armor> armor = products.stream()
                                    .filter(p -> p instanceof Armor)
                                    .map(p -> (Armor) p)
                                    .collect(Collectors.toList());

            // Filter and collect health items from products list
            List<Health> health = products.stream()
                                      .filter(p -> p instanceof Health)
                                      .map(p -> (Health) p)
                                      .collect(Collectors.toList());

            // Save each category to its respective JSON file
            JsonDB.saveWeapons(weapons.toArray(new Weapon[0]), "weapons.json");
            JsonDB.saveArmor(armor.toArray(new Armor[0]), "armor.json");
            JsonDB.saveHealthItems(health.toArray(new Health[0]), "health.json");

        } catch (IOException e) {
            // Print stack trace if saving fails
            e.printStackTrace();
        }
    }
    
    /**
     * Updates the inventory with a list of new products.
     * <p>
     * If a product already exists in the inventory (matched by name), its quantity and details are updated.
     * Otherwise, the product is added as a new item. After updating, the inventory is sorted.
     * </p>
     *
     * @param newProducts List of CombatGear products to add or update
     */
    public void updateInventory(List<CombatGear> newProducts) {
        for (CombatGear newProduct : newProducts) {
            
        	CombatGear item = findProductByName(newProduct.getName());
        	
            if (item != null) {
            	// Just increase the existing quantity
                item.setStoreQuantity(item.getStoreQuantity() + newProduct.getStoreQuantity());
            } else {
                // Add new product directly
                products.add(newProduct);
            }
        }

        sortAscending();
        
        for (CombatGear cg : products) {
            System.out.println("\n\n" + cg.getClass().getSimpleName() + ": " + cg);
        }
        saveInventory();
    }

    /**
     * Adds a product to the inventory and sorts the list by name.
     * 
     * @param product The CombatGear item to add
     */
    public void addProduct(CombatGear product) {
        // Add to products list
        products.add(product);
        
        // Keep inventory sorted by name
        sortAscending(); 
    }

    /**
     * Removes a product from the inventory.
     * 
     * @param product The CombatGear item to remove
     */
    public void removeProduct(CombatGear product) {
        // Remove product if it exists in the list
        products.remove(product);
    }

    /**
     * Returns a list of all products currently in the inventory.
     * <p>
     * Returns a copy of the internal list to prevent external modification.
     * </p>
     * 
     * @return List of CombatGear items
     */
    public List<CombatGear> viewProducts() {
        List<CombatGear> productsDisplayed = getProductList();
        if(productsDisplayed == null) {
            // Defensive check, though getProductList() always returns a copy
            return null;
        } else {
            return productsDisplayed;
        }
    }
    
    /**
     * Returns a copy of the internal product list.
     * <p>
     * Ensures external classes cannot modify the internal inventory directly.
     * </p>
     * 
     * @return Copy of the product list
     */
    public List<CombatGear> getProductList() {
        // Return a new list to maintain encapsulation
        return new ArrayList<>(products);
    }

    /**
     * Finds a product in the inventory by its name.
     * 
     * @param name Name of the product to search for
     * @return The CombatGear object if found, otherwise null
     */
    public CombatGear findProductByName(String name) {
        // Iterate through inventory and check names ignoring case
        for (CombatGear product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        // Return null if no match found
        return null; 
    }
    
    /**
     * Removes products from the inventory that are sold out (quantity = 0).
     * <p>
     * Useful for cleaning inventory of items that are no longer available.
     * </p>
     */
    public void removeSoldOutProducts() {
        // Temporary list to track products to remove
        List<CombatGear> soldOutProducts = new ArrayList<>();
        
        // Identify sold-out products
        for (CombatGear product : products) {
            if (product.getStoreQuantity() == 0) {
                soldOutProducts.add(product);
            }
        }

        // Remove all sold-out products from inventory
        products.removeAll(soldOutProducts);
    }

    /**
     * Updates the quantity of a product in the inventory.
     * 
     * @param product The product to update
     * @param newQty The new quantity value
     */
    public void updateStoreQuantity(CombatGear product, int newQty) {
        // Directly set the store quantity for the product
        product.setStoreQuantity(newQty);
    }
    
    /**
     * Sorts the inventory in ascending order:
     * Name (A–Z), then price (low–high).
     */
    public void sortAscending() {
        Collections.sort(products); 
    }

    /**
     * Sorts the inventory in descending order:
     * Name (Z–A), then price (high–low).
     */
    public void sortDescending() {
        products.sort(CombatGear.DESCENDING);
    }

}
