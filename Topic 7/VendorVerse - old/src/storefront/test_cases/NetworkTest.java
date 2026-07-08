package storefront.test_cases;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import storefront.inventory.InventoryManager;
import storefront.network.AdminService;
import storefront.network.StoreFrontServer;
import storefront.products.Sword;
import storefront.products.CombatGear;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the StoreFrontServer and AdminService communication.
 */
public class NetworkTest {

    private static StoreFrontServer server;
    private static InventoryManager inventory;
    private static AdminService adminService;

    @BeforeAll
    static void setupServer() throws InterruptedException {
        inventory = new InventoryManager();
        server = new StoreFrontServer(inventory);
        server.start();
        server.waitUntilStarted();  // Wait until server is ready
        adminService = new AdminService();
    }

    @AfterAll
    static void tearDownServer() {
        // Server runs infinitely; no clean shutdown implemented here.
        // If desired, implement a shutdown flag in StoreFrontServer for real tests.
    }

    @Test
    void testUpdateAndRetrieveInventory() {
        Sword sword = new Sword("Excalibur", "Legendary Sword", 100, 5, 50);
        List<CombatGear> products = List.of(sword);

        boolean updateSuccess = adminService.sendUpdateCommand(products);
        assertTrue(updateSuccess, "AdminService should successfully send update command");

        List<CombatGear> retrieved = adminService.sendRetrieveCommand();
        assertEquals(1, retrieved.size(), "Server should return exactly 1 product");
        CombatGear retrievedSword = retrieved.get(0);
        assertEquals("Excalibur", retrievedSword.getName(), "Product name should match");
        assertTrue(retrievedSword instanceof Sword, "Retrieved product should be a Sword");
        assertEquals(100, retrievedSword.getPrice(), "Product price should match");
    }

    @Test
    void testMultipleUpdates() {
        Sword sword1 = new Sword("Blade", "Sharp Sword", 50, 3, 20);
        Sword sword2 = new Sword("Katana", "Fast Sword", 70, 2, 30);

        boolean success1 = adminService.sendUpdateCommand(List.of(sword1));
        boolean success2 = adminService.sendUpdateCommand(List.of(sword2));

        assertTrue(success1 && success2, "Both updates should succeed");

        List<CombatGear> retrieved = adminService.sendRetrieveCommand();
        assertEquals(2, retrieved.size(), "Server should have 2 products after multiple updates");

        // Optional: verify both products exist by name
        assertTrue(retrieved.stream().anyMatch(p -> p.getName().equals("Blade")));
        assertTrue(retrieved.stream().anyMatch(p -> p.getName().equals("Katana")));
    }
}