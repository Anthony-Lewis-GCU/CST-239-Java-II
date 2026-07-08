package storefront.test_cases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import storefront.inventory.InventoryManager;
import storefront.products.Sword;
import storefront.products.CombatGear;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for InventoryManager class.
 */
public class InventoryManagementTest {

    private InventoryManager inventory;

    @BeforeEach
    void setup() {
        inventory = new InventoryManager();
    }

    @Test
    void testAddAndViewInventory() {
        Sword sword = new Sword("Excalibur", "Legendary Sword", 100, 5, 50);
        inventory.updateInventory(List.of(sword));

        List<CombatGear> products = inventory.viewProducts();
        assertEquals(1, products.size(), "Inventory should have 1 product");
        assertEquals("Excalibur", products.get(0).getName(), "Product name should match");
        assertEquals(100, products.get(0).getPrice(), "Product price should match");
        assertTrue(products.get(0) instanceof Sword, "Product should be a Sword");
    }

    @Test
    void testUpdateInventoryMultipleItems() {
        Sword sword1 = new Sword("Blade", "Sharp", 50, 3, 20);
        inventory.updateInventory(List.of(sword1));

        Sword sword2 = new Sword("Excalibur", "Legendary", 100, 2, 50);
        inventory.updateInventory(List.of(sword2));

        List<CombatGear> products = inventory.viewProducts();
        assertEquals(2, products.size(), "Inventory should contain 2 products");

        // Optional: check that both names exist in inventory
        assertTrue(products.stream().anyMatch(p -> p.getName().equals("Blade")));
        assertTrue(products.stream().anyMatch(p -> p.getName().equals("Excalibur")));
    }

    @Test
    void testRemoveSoldOutProducts() {
        Sword sword = new Sword("Broken Sword", "Useless", 10, 0, 5);
        inventory.updateInventory(List.of(sword));
        inventory.removeSoldOutProducts();

        List<CombatGear> products = inventory.viewProducts();
        assertTrue(products.isEmpty(), "Inventory should be empty after removing sold out products");
    }
}