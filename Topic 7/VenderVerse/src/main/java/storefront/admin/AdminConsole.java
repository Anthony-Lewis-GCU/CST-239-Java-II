package main.java.storefront.admin;

import main.java.storefront.network.AdminService;
import main.java.storefront.products.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main class for the Administration Console application.
 * <p>
 * Provides an interactive menu for an Admin User to send commands
 * over the network to the Store Front application, including updating
 * inventory and viewing current products.
 * </p>
 */
public class AdminConsole {

    private final AdminService adminService;

    /**
     * Default constructor for AdminConsole.
     * <p>
     * Initializes the AdminService responsible for sending commands
     * over the network to the Store Front application.
     * </p>
     */
    public AdminConsole() {
        this.adminService = new AdminService();
    }

    /**
     * Main entry point for the Administration Console.
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        AdminConsole console = new AdminConsole();
        console.start();
    }

    /**
     * Starts the admin console and displays the menu loop for interaction.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    sendUpdateInventory(scanner);
                    break;
                case "2":
                    retrieveInventory();
                    break;
                case "3":
                    System.out.println("Exiting Admin Console.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    /**
     * Displays the admin menu options.
     */
    private void showMenu() {
        System.out.println("\n=== Administration Console ===");
        System.out.println("1. Update Store Front Inventory (Send 'U')");
        System.out.println("2. View Store Front Inventory (Send 'R')");
        System.out.println("3. Exit");
    }

    /**
     * Prompts the admin interactively to input new products and sends a 'U' command
     * to the Store Front to update inventory.
     *
     * @param scanner Scanner for user input
     */
    private void sendUpdateInventory(Scanner scanner) {
        System.out.println("\n=== Add / Update Products in Inventory ===");
        System.out.println("You can add multiple products. Type 'done' when finished.");

        List<CombatGear> newProducts = new ArrayList<>();

        while (true) {
            System.out.print("\nEnter product type (Sword, Bow, Shield, Helmet, Health) or 'done': ");
            String type = scanner.nextLine().trim();

            if (type.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter product name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();

            int price = promptForInt(scanner, "Enter price: ");
            int storeQuantity = promptForInt(scanner, "Enter store quantity: ");
            int attribute1 = 0;
            int attribute2 = 0;

            if (type.equalsIgnoreCase("health")) {
                attribute1 = promptForInt(scanner, "Enter heal amount: ");
                attribute2 = promptForInt(scanner, "Enter the Recovery Speed (in percent): ");
            } else {
                attribute1 = promptForInt(scanner, "Enter damage/defense attribute: ");
            }

            CombatGear product = null;
            switch (type.toLowerCase()) {
                case "sword":
                    product = new Sword(name, description, price, storeQuantity, attribute1);
                    break;
                case "bow":
                    product = new Bow(name, description, price, storeQuantity, attribute1);
                    break;
                case "shield":
                    product = new Shield(name, description, price, storeQuantity, attribute1);
                    break;
                case "helmet":
                    product = new Helmet(name, description, price, storeQuantity, attribute1);
                    break;
                case "health":
                    product = new Health(name, description, price, storeQuantity, attribute1, attribute2);
                    break;
                default:
                    System.out.println("Unknown type. Skipping this entry.");
            }

            if (product != null) {               
                
                newProducts.add(product);
                System.out.println("\nProduct added to batch.");
            }
        }

        if (!newProducts.isEmpty()) {
            boolean success = adminService.sendUpdateCommand(newProducts);
            if (success) {
                System.out.println("\nInventory updated successfully!");
            } else {
                System.out.println("\nFailed to update inventory. Check server connection.");
            }
        } else {
            System.out.println("\nNo products entered. Inventory not updated.");
        }
    }

    /**
     * Helper method to safely read an integer from the console.
     */
    private int promptForInt(Scanner scanner, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
        
        return value;
    }

    /**
     * Sends an 'R' command to the Store Front to retrieve inventory
     * and displays it in a readable format on the console.
     */
    private void retrieveInventory() {
        List<CombatGear> inventory = adminService.sendRetrieveCommand();

        if (inventory == null || inventory.isEmpty()) {
            System.out.println("\n--- Store Front Inventory is Empty ---");
            return;
        }

        System.out.println("\n--- Store Front Inventory ---");
        for (CombatGear product : inventory) {
            if (product.getStoreQuantity() > 0) {
                System.out.println(product);
            }
        }
    }
}