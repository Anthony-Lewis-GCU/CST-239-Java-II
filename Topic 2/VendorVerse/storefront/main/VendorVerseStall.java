package storefront.main;

import storefront.products.*;
import storefront.cart.*;
import storefront.inventory.InventoryManager;
import java.util.List;
import java.util.Scanner;


public class VendorVerseStall {

    /**
     * The main entry point of the VendorVerse Stall program.
     * Initializes the store inventory, provides a console menu, and manages user interactions.
     * 
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize the inventory, shopping cart, and input scanner
        InventoryManager inventory = new InventoryManager();
        ShoppingCart cart = new ShoppingCart();
        VendorVerseStall store = new VendorVerseStall(); // create an instance
        Scanner scanner = new Scanner(System.in);

        // Initialize the store with a selection of sample products
        store.initializeInventory(inventory);

        boolean running = true;

        // Main store interaction loop
        while (running) {
            System.out.println("\n=== Welcome to VenderVerse Stall ===");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            // Process user menu selection
            switch (choice) {
                case "1":
                    store.viewProducts(inventory);
                    break;
                case "2":
                	store.addProductToCart(inventory, cart, scanner);
                    break;
                case "3":
                	store.removeProductFromCart(cart, inventory, scanner);
                    break;
                case "4":
                	store.viewCart(cart);
                    System.out.println("Total Value: $" + cart.calculateTotal());
                    break;
                    
                case "5":
                	store.checkout(cart);
                    break;
                case "6":
                    running = false;
                    System.out.println("Thank you for visiting VenderVerse!");
                    System.out.println("We will see you next time!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        // Close the input scanner
        scanner.close();
    }

    /**
     * Populates the InventoryManager with sample CombatGear items.
     * 
     * @param inventory The inventory manager to populate
     */
    private void initializeInventory(InventoryManager inventory) {
        inventory.addProduct(new Sword("Excalibur", "Legendary Sword", 100, 1, 50));
        inventory.addProduct(new Bow("Longbow", "Range Weapon", 75, 2, 30));
        inventory.addProduct(new Shield("Iron Shield", "Strong defense", 50, 2, 25));
        inventory.addProduct(new Helmet("Steel Helmet", "Protects the head", 30, 5, 15));
        inventory.addProduct(new Health("Potion", "Restores health", 10, 10, 20));
    }

    /**
     * Displays all available products currently in the inventory.
     * 
     * @param inventory The inventory manager containing available products
     */
    private  void viewProducts(InventoryManager inventory) {
        List<CombatGear> products = inventory.getProductList();
        
        System.out.println("\n--- Products Available ---");
        for (CombatGear product : products) {
            System.out.println(product);
        }
    }

    /**
     * Allows the user to add a product from the inventory into their shopping cart.
     * Decreases inventory quantity by one upon successful addition.
     * 
     * @param inventory The current inventory manager
     * @param cart      The user's shopping cart
     * @param scanner   Scanner object for user input
     */
    private void addProductToCart(InventoryManager inventory, ShoppingCart cart, Scanner scanner) {
        int quantityAdded;
        
    	System.out.print("Enter the product name to add to cart: ");
        String name = scanner.nextLine();
        
        //Searches inventory for product offered
        CombatGear product = inventory.findProductByName(name);
        
        //Allows the user to indicate desired Quantity
        System.out.print("How many do you want to add (" + product.getStoreQuantity() + " in stock): ");
        quantityAdded = scanner.nextInt();
        
        if (product != null && product.getStoreQuantity() > 0) {
            cart.addToCart(product, quantityAdded);
            inventory.updateStoreQuantity(product, product.getStoreQuantity() - quantityAdded);
            
            System.out.println(product.getName() + " added to cart.");
        } else {
            System.out.println("Product not found or out of stock.");
        }
    }

    /**
     * Allows the user to remove a product from their cart based on product name.
     * 
     * @param cart    The user's shopping cart
     * @param scanner Scanner object for user input
     */
    private void removeProductFromCart(ShoppingCart cart, InventoryManager inventory, Scanner scanner) {
        int quantityRemoved;
        
        System.out.print("Enter the product name to remove from cart: ");      
        String name = scanner.nextLine();
        
        // Searches Cart for product
        CartItem item = cart.findCartItemByName(name);

      //Allows the user to indicate desired Quantity
        System.out.print("How many do you want to remove (" + item.getQuantity() + " in cart): ");
        quantityRemoved = scanner.nextInt();
        
        if (item != null && item.getQuantity() > 0) {
            cart.removeFromCart(item, quantityRemoved); 
            
            CombatGear product = item.getProduct(); // get the actual product
            inventory.updateStoreQuantity(product, product.getStoreQuantity() + quantityRemoved);
            
            System.out.println(item.getProduct().getName() + " removed from cart.");
        } else {
            System.out.println("Product not found or out of stock.");
        }
    }

    /**
     * Displays the contents of the user's shopping cart.
     * Shows a message if the cart is empty.
     * 
     * @param cart The user's shopping cart
     */
    private void viewCart(ShoppingCart cart) {
        List<CartItem> items = cart.viewCart();
        if (items.isEmpty()) {
            System.out.println("\nYour cart is empty.");
        } else {
            System.out.println("\n--- Your Cart ---");
            for (CartItem item : items) {
                System.out.println(item);
            }
        }
    }

    /**
     * Performs checkout by calculating the total cost of items in the cart,
     * displaying the total, and clearing the cart afterward.
     * 
     * @param cart The user's shopping cart
     */
    private void checkout(ShoppingCart cart) {
        int total = cart.calculateTotal();
        System.out.println("\nTotal cost: $" + total);
        cart.clearCart();
        System.out.println("Thank you for your purchase!");
    }
}
