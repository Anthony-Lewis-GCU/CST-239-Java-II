package storefront.test_cases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import storefront.cart.CartItem;
import storefront.cart.ShoppingCart;
import storefront.inventory.InventoryManager;
import storefront.products.Sword;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ShoppingCart operations.
 */
public class ShoppingCartTest {

    private ShoppingCart cart;
    private InventoryManager inventory;
    private Sword sword;

    @BeforeEach
    void setUp() {
        inventory = mock(InventoryManager.class); // Mocked inventory
        cart = new ShoppingCart();
        sword = new Sword("Excalibur", "Legendary Sword", 100, 5, 50);

        when(inventory.getStoreQuantity(sword)).thenReturn(5);
    }

    @Test
    void testAddToCartNewProduct() {
        ShoppingCart.AddResult result = cart.addToCart(sword, 2, inventory);
        assertEquals(ShoppingCart.AddResult.ADDED_NEW, result);

        List<CartItem> items = cart.viewCart();
        assertNotNull(items);
        assertEquals(1, items.size());
        assertEquals(2, items.get(0).getQuantity());

        verify(inventory).updateStoreQuantity(sword, sword.getStoreQuantity() - 2);
    }

    @Test
    void testAddToCartUpdateExisting() {
        cart.addToCart(sword, 2, inventory);
        ShoppingCart.AddResult result = cart.addToCart(sword, 1, inventory);
        assertEquals(ShoppingCart.AddResult.UPDATED_EXISTING, result);

        assertEquals(3, cart.viewCart().get(0).getQuantity());
        verify(inventory, times(2)).updateStoreQuantity(eq(sword), anyInt());
    }

    @Test
    void testAddToCartTooMany() {
        ShoppingCart.AddResult result = cart.addToCart(sword, 10, inventory);
        assertEquals(ShoppingCart.AddResult.TOO_MANY, result);
    }

    @Test
    void testRemoveFromCartPartialAndAll() {
        cart.addToCart(sword, 3, inventory);
        CartItem item = cart.findCartItemByName("Excalibur");

        ShoppingCart.RemoveResult partial = cart.removeFromCart(item, 2, inventory);
        assertEquals(ShoppingCart.RemoveResult.REMOVED_PARTIAL, partial);
        assertEquals(1, item.getQuantity());

        ShoppingCart.RemoveResult all = cart.removeFromCart(item, 1, inventory);
        assertEquals(ShoppingCart.RemoveResult.REMOVED_ALL, all);
        assertNull(cart.findCartItemByName("Excalibur"));
    }

    @Test
    void testCalculateTotal() {
        cart.addToCart(sword, 2, inventory);
        assertEquals(200, cart.calculateTotal());
    }

    @Test
    void testSortAscendingDescending() {
        Sword sword2 = new Sword("Axe", "Sharp Axe", 80, 3, 30);
        cart.addToCart(sword, 1, inventory);
        cart.addToCart(sword2, 1, inventory);

        cart.sortAscending();
        List<CartItem> itemsAsc = cart.viewCart();
        assertEquals("Axe", itemsAsc.get(0).getProduct().getName());

        cart.sortDescending();
        List<CartItem> itemsDesc = cart.viewCart();
        assertEquals("Excalibur", itemsDesc.get(0).getProduct().getName());
    }

    @Test
    void testEmptyCartToInventory() {
        cart.addToCart(sword, 2, inventory);
        String msg = cart.emptyCartToInventory(inventory);
        assertEquals("Cart has been cleared and all items returned to inventory.", msg);
        assertNull(cart.viewCart());
        verify(inventory, times(1)).updateStoreQuantity(sword, sword.getStoreQuantity() + 2);
    }

    @Test
    void testCheckoutClearsCartAndUpdatesInventory() {
        cart.addToCart(sword, 2, inventory);

        when(inventory.removeSoldOutProducts()).thenReturn(null); // Optional mock behavior

        String receipt = cart.checkout(inventory);
        assertTrue(receipt.contains("Total cost: $200"));
        assertNull(cart.viewCart());
        verify(inventory).removeSoldOutProducts();
        verify(inventory).saveInventory();
    }
}