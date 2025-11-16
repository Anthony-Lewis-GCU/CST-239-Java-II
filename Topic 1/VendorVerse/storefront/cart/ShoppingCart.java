package storefront.cart;

import storefront.products.CombatGear;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
	private List<CombatGear> cartItems;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }

    // Add a product to the cart
    public void addToCart(CombatGear product) {
        cartItems.add(product);
    }

    // Remove a product from the cart
    public void removeFromCart(CombatGear product) {
        cartItems.remove(product);
    }

    // View all items in the cart
    public List<CombatGear> viewCart() {
        return new ArrayList<>(cartItems); // return a copy for safety
    }

    // Calculate total cost of items in the cart
    public int checkout() {
        int total = 0;
        for (CombatGear p : cartItems) {
            total += p.getPrice();
        }
        return total;
    }

    // Optional: clear the cart
    public void clearCart() {
        cartItems.clear();
    }
}
