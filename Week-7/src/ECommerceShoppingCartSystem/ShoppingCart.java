package ECommerceShoppingCartSystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a shopping cart in the e-commerce system.
 * Manages products added by the customer and calculates totals.
 */
public class ShoppingCart {
    private List<Product> cartItems;
    private double totalPrice;

    /**
     * Constructs a new empty ShoppingCart.
     */
    public ShoppingCart() {
        this.cartItems = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Adds a product to the shopping cart.
     */
    public void addProduct() {
        System.out.println("Product added to cart.");
    }

    /**
     * Removes a product from the shopping cart.
     */
    public void removeProduct() {
        System.out.println("Product removed from cart.");
    }

    /**
     * Calculates and displays the total price of all items in the cart.
     */
    public void calculateTotalPrice() {
        System.out.println("Total price calculated: " + totalPrice);
    }

    /**
     * Displays all items currently in the shopping cart.
     */
    public void viewCartItems() {
        System.out.println("Viewing cart items...");
    }
}



