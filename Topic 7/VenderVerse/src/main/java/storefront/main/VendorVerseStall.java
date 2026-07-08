package main.java.storefront.main;

import main.java.storefront.products.*;

import main.java.storefront.cart.*;
import main.java.storefront.inventory.InventoryManager;
import main.java.storefront.network.StoreFrontServer;

import java.util.List;
import java.util.Scanner;

/**
 * Main class for the VendorVerse Stall console application.
 * <p>
 * Provides an interactive menu for users to view inventory, add/remove products
 * from their shopping cart, and perform checkout operations.
 * </p>
 */
public class VendorVerseStall {
	/**
	 * Default constructor for the VendorVerseStall class.
	 * 
	 * This constructor initializes a new instance of the VendorVerseStall class.
	 * Currently, no special initialization is performed.
	 */
	public VendorVerseStall() {
		// No Initialization steps necessary
	}
    /**
     * The main entry point of the VendorVerse Stall program.
     * <p>
     * Initializes the store inventory, shopping cart, and scanner for user input.
     * Displays a menu and handles user interactions in a loop until the user exits.
     * </p>
     * 
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize inventory manager (loads existing inventory or defaults)
        InventoryManager inventory = new InventoryManager(); 

        // Start the server service
        StoreFrontServer server = new StoreFrontServer(inventory);
        server.start(); // <-- starts the server in a background thread
        server.waitUntilStarted();
        
        // Initialize shopping cart
        ShoppingCart cart = new ShoppingCart();
        
        // Create instance of VendorVerseStall to call instance methods
        VendorVerseStall store = new VendorVerseStall(); 
        
        // Scanner for reading user input
        Scanner scanner = new Scanner(System.in);

        boolean isOpen = true; // Controls main menu loop

        // Main store interaction loop
        while (isOpen) {
            // Display menu
            System.out.println("\n=== Welcome to VenderVerse Stall ===");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Empty Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            // Process menu selection
            switch (choice) {
                case "1": 
                    store.getProducts(inventory, scanner);
                    break;
                case "2":
                    store.addProductToCartPrompt(inventory, cart, scanner);
                    break;
                case "3":
                    store.removeProductFromCartPrompt(cart, inventory, scanner);
                    break;
                case "4":
                    store.displayCart(cart, scanner);
                    break;
                case "5":
                    store.emptyItemsFromCart(cart, inventory);
                    break;   
                case "6":
                    store.processCheckout(cart, inventory);
                    break;
                case "7":
                    // Exit the store
                    isOpen = false;
                    System.out.println("Thank you for visiting VenderVerse!");
                    System.out.println("We will see you next time!");
                    break;
                default:
                    // Handle invalid menu option
                    System.out.println("Invalid option. Try again.");
            }
        }

        // Close the scanner to release resources
        scanner.close();
    }
    
    /**
     * Displays all available products in the inventory that have stock.
     * 
     * @param inventory The current inventory manager
     */
    private void getProducts(InventoryManager inventory, Scanner scanner) {
        while (true) {
        	System.out.println("\nSort options: \n1. Ascending (A–Z, low–high)  \n2. Descending (Z–A, high–low)");
        	String sortChoice = scanner.nextLine();

        	if (sortChoice.equals("1")) {
                inventory.sortAscending();
                break; // exit loop after valid input
            } else if (sortChoice.equals("2")) {
                inventory.sortDescending();
                break; // exit loop after valid input
            } else {
                System.out.println("Invalid input. Please enter 1 or 2.");
            }
        }
        
        List<CombatGear> gearList = inventory.viewProducts();
        boolean isFound = false; // Track if any products are actually in stock

        if (gearList == null) {
            System.out.println("\n--- No Products Found ---");
        } else {
            System.out.println("\n--- Products Available ---");
            for (CombatGear product : gearList) {
                if (product.getStoreQuantity() > 0) {
                    isFound = true; // At least one item is in stock
                    System.out.println(product); // Display product info
                }
            }
        }

        if (!isFound) {
            System.out.println("All products out of stock.. Sorry for the inconvenience!!");
        }
    }
    
    /**
     * Allows the user to add a product from the inventory to their shopping cart.
     * <p>
     * Prompts the user for a product name and quantity, validates input,
     * and updates both the shopping cart and inventory accordingly.
     * </p>
     * 
     * @param inventory The current inventory manager
     * @param cart      The user's shopping cart
     * @param scanner   Scanner object for user input
     */
    private void addProductToCartPrompt(InventoryManager inventory, ShoppingCart cart, Scanner scanner) {
        System.out.println("\nType 'cancel' to return to the main menu.");
        
        CombatGear product = null;

        // Prompt until a valid product is selected
        while (product == null) {
            System.out.print("\nEnter product name to add: ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("cancel")) {
                System.out.println("    Operation cancelled.");
                return; // Exit method
            }

            product = inventory.findProductByName(name);

            if (product == null) {
                System.out.println("    Product not found. Try again.");
            }
        }

        // Prompt for quantity to remove from inventory
        int quantityRemoved = 0;
        while (true) {
            System.out.print("\nHow many do you want to remove (" + product.getStoreQuantity() + " in inventory): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("cancel")) {
                System.out.println("   Operation cancelled.");
                return;
            }

            try {
                quantityRemoved = Integer.parseInt(input); 
                if (quantityRemoved > 0 && quantityRemoved <= product.getStoreQuantity()) {
                    break; // Valid quantity entered
                } else {
                    System.out.println("   Please enter a number between 1 and " + product.getStoreQuantity() + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number or 'cancel'.");
            }
        }

        // Attempt to add to cart and handle result
        ShoppingCart.AddResult result = cart.addToCart(product, quantityRemoved, inventory);

        switch (result) {
            case OUT_OF_STOCK:
                System.out.println("    This product is out of stock.");
                break;
            case TOO_MANY:
                System.out.println("    Cannot add more than available stock (" + product.getStoreQuantity() + ").");
                break;
            case UPDATED_EXISTING:
                System.out.println("    Updated quantity of " + product.getName() + " in cart.");
                break;
            case ADDED_NEW:
                System.out.println("    " + product.getName() + " added to cart.");
                break;
            case NOT_FOUND:
                System.out.println("    Product not found."); // Should not happen
                break;
            default:
                System.out.println("    No result recorded");
        }
    }
    
    /**
     * Allows the user to remove a product from the shopping cart.
     * <p>
     * Prompts for product name and quantity, validates input,
     * and updates both cart and inventory accordingly.
     * </p>
     * 
     * @param cart      The user's shopping cart
     * @param inventory The current inventory manager
     * @param scanner   Scanner object for user input
     */
    private void removeProductFromCartPrompt(ShoppingCart cart, InventoryManager inventory, Scanner scanner) {
        System.out.println("\nType 'cancel' at any time to return to the main menu.");

        CartItem item = null;

        // Prompt until a valid cart item is selected
        while (item == null) {
            System.out.print("\nEnter the product name to remove from cart: ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("cancel")) {
                System.out.println("    Operation cancelled.");
                return;
            }

            item = cart.findCartItemByName(name);

            if (item == null) {
                System.out.println("    This item is not in your cart. Please try again.");
            }
        }

        // Prompt for quantity to remove
        int quantityRemoved = 0;
        while (true) {
            System.out.print("\nHow many do you want to remove (" + item.getQuantity() + " in cart): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("cancel")) {
                System.out.println("   Operation cancelled.");
                return;
            }

            try {
                quantityRemoved = Integer.parseInt(input);
                if (quantityRemoved > 0 && quantityRemoved <= item.getQuantity()) {
                    break; // Valid quantity
                } else {
                    System.out.println("   Please enter a number between 1 and " + item.getQuantity() + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number or 'cancel'.");
            }
        } 

        // Attempt to remove from cart and handle result
        ShoppingCart.RemoveResult result = cart.removeFromCart(item, quantityRemoved, inventory); 

        switch (result) {
            case NOT_FOUND:
                System.out.println("    This item was not found in the cart."); // Should not happen
                break;
            case TOO_MANY:
                System.out.println("    Cannot remove more than is in the cart.");
                break;
            case REMOVED_PARTIAL:
                System.out.println("    Updated quantity of " + item.getProduct().getName() + " in cart.");
                break;
            case REMOVED_ALL:
                System.out.println("    " + item.getProduct().getName() + " removed from cart.");
                break;
            default:
                System.out.println("    No result recorded.");
        }
    }
    
    /**
     * Processes the checkout operation for the shopping cart.
     * <p>
     * Calls the cart's checkout method and displays the result.
     * </p>
     * 
     * @param cart      The user's shopping cart
     * @param inventory The current inventory manager
     */
    private void processCheckout(ShoppingCart cart, InventoryManager inventory) {
        // Display checkout summary and update inventory
        System.out.println(cart.checkout(inventory));
    }
    
    /**
     * Displays all items currently in the shopping cart along with the total value.
     * 
     * @param cart The user's shopping cart
     */
    private void displayCart(ShoppingCart cart, Scanner scanner) {
        while (true) {
        	System.out.println("\nSort options: \n1. Ascending (A–Z, low–high)  \n2. Descending (Z–A, high–low)");
        	String sortChoice = scanner.nextLine();

        	if (sortChoice.equals("1")) {
                cart.sortAscending();
                break; // exit loop after valid input
            } else if (sortChoice.equals("2")) {
                cart.sortDescending();
                break; // exit loop after valid input
            } else {
                System.out.println("Invalid input. Please enter 1 or 2.");
            }
        }
        
        List<CartItem> cartCopy = cart.viewCart();

        if (cartCopy == null) {
            System.out.println("\nYour cart is empty!");
        } else {
            System.out.println("\n--- Items in your Cart ---");
            for (CartItem item : cartCopy) {
                System.out.println(item);
            }
            // Display total cart value
            System.out.println("\nTotal Value: $" + cart.calculateTotal());
        }
    }
    
    /**
     * Empties all items from the cart and returns them to the inventory.
     * 
     * @param cart      The user's shopping cart
     * @param inventory The current inventory manager
     */
    private void emptyItemsFromCart(ShoppingCart cart, InventoryManager inventory) {
        // Call cart method to return items to inventory and display result
        String result = cart.emptyCartToInventory(inventory);
        System.out.println("    "  + result);
    }
}