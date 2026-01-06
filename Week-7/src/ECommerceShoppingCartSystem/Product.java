package ECommerceShoppingCartSystem;

/**
 * Represents a product in the e-commerce shopping cart system.
 * Stores product information including pricing and inventory details.
 */
public class Product {
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;

    /**
     * Constructs a new Product with the specified details.
     */
    public Product(String productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Displays all details of the product to the console.
     */
    public void getDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Stock Quantity: " + stockQuantity);
    }

    /**
     * Checks whether the product is currently in stock.
     */
    public void checkAvailability() {
        if (stockQuantity > 0) {
            System.out.println("Product is available.");
        } else {
            System.out.println("Product is out of stock.");
        }
    }
}



