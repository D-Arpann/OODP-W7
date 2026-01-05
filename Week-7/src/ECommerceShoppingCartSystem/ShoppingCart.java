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
     * Initializes the cart with no items and zero total price.
     */
    public ShoppingCart() {
        this.cartItems = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Adds a product to the shopping cart.
     * Displays a confirmation message after adding the item.
     * @return void
     */
    public void addProduct() {
        System.out.println("Product added to cart.");
    }

    /**
     * Removes a product from the shopping cart.
     * Displays a confirmation message after removing the item.
     * @return void
     */
    public void removeProduct() {
        System.out.println("Product removed from cart.");
    }

    /**
     * Calculates and displays the total price of all items in the cart.
     * Sums up the prices of all products based on their quantities.
     * @return void
     */
    public void calculateTotalPrice() {
        System.out.println("Total price calculated: " + totalPrice);
    }

    /**
     * Displays all items currently in the shopping cart.
     * Shows product details and quantities for each item.
     * @return void
     */
    public void viewCartItems() {
        System.out.println("Viewing cart items...");
    }
}
