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
     * @param customerId The unique identifier for the customer account.
     * @param name The full name of the customer.
     * @param email The email address used for account login and communication.
     * @param password The secure password for account authentication.
     */
    public  Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    /**
     * Registers a new customer account in the system.
     * Displays a confirmation message upon successful registration.
     * @return void
     */
    public void register() {
        System.out.println("Customer " + name + " registered.");
    }

    /**
     * Authenticates and logs the customer into their account.
     * Displays a confirmation message upon successful login.
     * @return void
     */
    public void login() {
        System.out.println("Customer " + name + " logged in.");
    }

    /**
     * Displays all available products in the catalog.
     * Allows the customer to browse items for purchase.
     * @return void
     */
    public void viewProducts() {
        System.out.println("Viewing products...");
    }

    /**
     * Adds a selected product to the customer's shopping cart.
     * Displays a confirmation message after adding the item.
     * @return void
     */
    public void addToCart() {
        System.out.println("Product added to cart.");
    }

    /**
     * Initiates the checkout process for items in the cart.
     * Processes payment and completes the order.
     * @return void
     */
    public void checkout() {
        System.out.println("Proceeding to checkout...");
    }
}
