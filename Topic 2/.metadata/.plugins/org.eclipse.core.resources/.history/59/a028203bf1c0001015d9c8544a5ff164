package storefront.main;

import storefront.products.*;
import storefront.inventory.InventoryManager;
import storefront.cart.ShoppingCart;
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
        Scanner scanner = new Scanner(System.in);

        // Initialize the store with a selection of sample products
        initializeInventory(inventory);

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
                    viewProducts(inventory);
                    break;
                case "2":
                    addProductToCart(inventory, cart, scanner);
                    break;
                case "3":
                    removeProductFromCart(cart, scanner);
                    break;
                case "4":
                    viewCart(cart);
                    break;
                case "5":
                    checkout(cart);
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
    private static void initializeInventory(InventoryManager inventory) {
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
    private static void viewProducts(InventoryManager inventory) {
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
    private static void addProductToCart(InventoryManager inventory, ShoppingCart cart, Scanner scanner) {
        System.out.print("Enter the product name to add to cart: ");
        String name = scanner.nextLine();
        CombatGear product = inventory.findProductByName(name);

        if (product != null && product.getQuantity() > 0) {
            cart.addToCart(product);
            inventory.updateQuantity(product, product.getQuantity() - 1);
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
    private static void removeProductFromCart(ShoppingCart cart, Scanner scanner) {
        System.out.print("Enter the product name to remove from cart: ");
        
        String name = scanner.nextLine();
        List<CombatGear> cartItems = cart.viewCart();
        CombatGear toRemove = null;

        // Search for the item in the cart
        for (CombatGear p : cartItems) {
            if (p.getName().equalsIgnoreCase(name)) {
                toRemove = p;
                break;
            }
        }

        // Remove the item if found
        if (toRemove != null) {
            cart.removeFromCart(toRemove);
            System.out.println(toRemove.getName() + " removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    /**
     * Displays the contents of the user's shopping cart.
     * Shows a message if the cart is empty.
     * 
     * @param cart The user's shopping cart
     */
    private static void viewCart(ShoppingCart cart) {
        List<CombatGear> items = cart.viewCart();
        if (items.isEmpty()) {
            System.out.println("\nYour cart is empty.");
        } else {
            System.out.println("\n--- Your Cart ---");
            for (CombatGear item : items) {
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
    private static void checkout(ShoppingCart cart) {
        int total = cart.checkout();
        System.out.println("\nTotal cost: $" + total);
        cart.clearCart();
        System.out.println("Thank you for your purchase!");
    }
}
