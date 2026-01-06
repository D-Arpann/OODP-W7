package ECommerceShoppingCartSystem;

/**
 * Represents a customer in the e-commerce shopping cart system.
 * Handles customer account management and shopping operations.
 */
public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String password;

    /**
     * Constructs a new Customer with the specified details.
     */
    public  Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    /**
     * Registers a new customer account in the system.
     */
    public void register() {
        System.out.println("Customer " + name + " registered.");
    }

    /**
     * Authenticates and logs the customer into their account.
     */
    public void login() {
        System.out.println("Customer " + name + " logged in.");
    }

    /**
     * Displays all available products in the catalog.
     */
    public void viewProducts() {
        System.out.println("Viewing products...");
    }

    /**
     * Adds a selected product to the customer's shopping cart.
     */
    public void addToCart() {
        System.out.println("Product added to cart.");
    }

    /**
     * Initiates the checkout process for items in the cart.
     */
    public void checkout() {
        System.out.println("Proceeding to checkout...");
    }
}




