import common.*;
import products.*;
import users.*;
import cart.*;
import orders.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();
        UserService userService = new UserService();
        CartService cartService = new CartService();
        OrderService orderService = new OrderService();
        AuthService authService = new AuthService();


        User user1 = userService.registerUser("Mridul", "mm@gmail.com", "pass123");
        User user2 = userService.registerUser("Ninja", "Ninja@gmail.com", "ninja");


        userService.updateUser(user1.getId(), "Mridul", "mridul@example.com", "newpass123");

        // Auth user
        try {
            authService.login(user1, "newpass123");
            System.out.println(user1.getName() + " login: Success");
        } catch (AuthenticationException e) {
            System.out.println(user1.getName() + " login: Failed");
        }

        User fetchedUser = userService.getUser(user1.getId());
        System.out.println("Fetched user: " + fetchedUser);


        System.out.println("All users: " + userService.getAllUsers());


        Product prod1 = productService.addProduct("Laptop", "Electronics", 1200.00);
        Product prod2 = productService.addProduct("Chair", "Furniture", 150.00);
        Product prod3 = productService.addProduct("Phone", "Electronics", 800.00);

        // Added discount and Black Friday to a product
        Product discountedLaptop = new DiscountedProduct(prod1, 10.0); // 10% discount
        Product blackFridayPhone = new BlackFridayProduct(prod3); // 50% off

        System.out.println("Discounted Laptop: " + discountedLaptop);
        System.out.println("Black Friday Phone: " + blackFridayPhone);

        productService.updateProduct(prod2.getId(), "Office Chair", "Furniture", 180.00);

        // Get product
        Product fetchedProduct = productService.getProduct(prod1.getId());
        System.out.println("Fetched product: " + fetchedProduct);

        // Get all products
        System.out.println("All products: " + productService.getAllProducts());

        // Strategy: Search products
        System.out.println("Search by name 'Laptop': " + productService.search(new NameSearchStrategy(), "Laptop"));
        System.out.println("Search by category 'Electronics': " + productService.search(new CategorySearchStrategy(), "Electronics"));
        System.out.println("Search by price range 190-1010: " + productService.searchByPriceRange(190, 1010));

        // Cart management
        cartService.addItemToCart(user1.getId(), discountedLaptop);
        cartService.addItemToCart(user1.getId(), prod2);
        cartService.addItemToCart(user1.getId(), blackFridayPhone);

        cartService.removeItemFromCart(user1.getId(), prod2.getId());

        System.out.println("Cart contents for " + user1.getName() + ": " + cartService.viewCart(user1.getId()));
        System.out.println("Total price in cart: " + cartService.calculateTotal(user1.getId()));


        Order order = orderService.placeOrder(user1.getId(), cartService);
        System.out.println("Order placed: " + order);


        System.out.println("Order history for " + user1.getName() + ": " + orderService.getOrderHistory(user1.getId()));

        // with 0 items in cart
        try {
            orderService.placeOrder(user1.getId(), cartService);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
    }
}