package cart;

import products.Product;
import java.util.*;

public class CartService {
    private final Map<Integer, Cart> carts = new HashMap<>();

    public Cart getCart(int userId) {
        return carts.computeIfAbsent(userId, Cart::new);
    }

    public void addItemToCart(int userId, Product product) {
        getCart(userId).addItem(product);
    }

    public void removeItemFromCart(int userId, int productId) {
        getCart(userId).removeItem(productId);
    }

    public Collection<Product> viewCart(int userId) {
        return getCart(userId).getItems();
    }

    public double calculateTotal(int userId) {
        return getCart(userId).getTotalPrice();
    }

    public void clearCart(int userId) {
        getCart(userId).clear();
    }
}