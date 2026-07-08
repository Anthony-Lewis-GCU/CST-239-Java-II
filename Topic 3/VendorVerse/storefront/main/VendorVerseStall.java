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
        InventoryManager inventory = new InventoryManager();   // The Constructor in here initializes the inventory
        ShoppingCart cart = new ShoppingCart();
        VendorVerseStall store = new VendorVerseStall(); // create an instance
        Scanner scanner = new Scanner(System.in);


        boolean isOpen = true;

        // Main store interaction loop
        while (isOpen) {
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

            // Process user menu selection
            switch (choice) {
                case "1": 
                    store.getProducts(inventory);
                    break;
                case "2":
                	store.addProductToCartPrompt(inventory, cart, scanner);
                    break;
                case "3":
                	store.removeProductFromCartPrompt(cart, inventory, scanner);
                    break;
                case "4":
                	store.displayCart(cart);
                    break;
                case "5":
                	store.emptyItemsFromCart(cart, inventory);
                    break;   
                case "6":
                	store.processCheckout(cart);
                    break;
                case "7":
                    isOpen = false;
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
    
    private void getProducts(InventoryManager inventory) {
    	List<CombatGear> gearList = inventory.viewProducts();
    	boolean isFound = false;
    	
    	if(gearList == null) {
    		System.out.println("\n--- No Products Found ---");
    	} else {
    		System.out.println("\n--- Products Available ---");
            for (CombatGear product : gearList) {
            	if(product.getStoreQuantity() > 0) {
            		isFound = true;
            		System.out.println(product);
            	}
            }
    	}
    	
    	if(isFound == false) {
    		System.out.println("All products out of stock.. Sorry for the inconvenience!!");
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
    private void addProductToCartPrompt(InventoryManager inventory, ShoppingCart cart, Scanner scanner) {

        System.out.println("\nType 'cancel' to return to the main menu.");
        
        CombatGear product = null;

        // Prompt for product
        while (product == null) {
            System.out.print("\nEnter product name to add: ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("cancel")) {
                System.out.println("    Operation cancelled.");
                return;
            }

            product = inventory.findProductByName(name);

            if (product == null) {
                System.out.println("    Product not found. Try again.");
            }
        }

        // Prompt for a valid quantity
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
                    break; // valid quantity
                } else {
                    System.out.println("   Please enter a number between 1 and " + product.getStoreQuantity() + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number or 'cancel'.");
            }
        }

        // Call addToCart and respond based on result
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
            	System.out.println("    Product not found."); // should never happen because we validated earlier
            	break;
            default:
            	System.out.println("    No result recorded");
        }
    }
    
    private void removeProductFromCartPrompt(ShoppingCart cart, InventoryManager inventory, Scanner scanner) {
        System.out.println("\nType 'cancel' at any time to return to the main menu.");

        CartItem item = null;

        // Prompt for a valid cart item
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

        // Prompt for a valid quantity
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
                    break; // valid quantity
                } else {
                    System.out.println("   Please enter a number between 1 and " + item.getQuantity() + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number or 'cancel'.");
            }
        } 

        // Call removeFromCart and handle results via enum
        ShoppingCart.RemoveResult result = cart.removeFromCart(item, quantityRemoved, inventory); 

        switch (result) {
            case NOT_FOUND:
                System.out.println("    This item was not found in the cart."); // should not happen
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
    
    private void processCheckout(ShoppingCart cart) {
    	System.out.println(cart.checkout());
    }
    
    private void displayCart(ShoppingCart cart) {
    	List<CartItem> cartCopy = cart.viewCart();
    	
    	if(cartCopy == null) {
    		System.out.println("\nYour cart is empty!");
    	} else {
    		System.out.println("\n--- Items in your Cart ---");
            for (CartItem item : cartCopy) {
            	System.out.println(item);
            }
    		System.out.println("\nTotal Value: $" + cart.calculateTotal());
    	}
    }
    
    private void emptyItemsFromCart(ShoppingCart cart, InventoryManager inventory) {
    	String result = cart.emptyCartToInventory(inventory);
    	
    	System.out.println("    "  + result);
    }
}
