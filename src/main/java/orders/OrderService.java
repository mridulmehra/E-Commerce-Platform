package orders;

import cart.CartService;
import products.Product;
import java.util.*;

public class OrderService {
    private final Map<Integer, List<Order>> userOrders = new HashMap<>();
    private int nextOrderId = 1;

    public Order placeOrder(int userId, CartService cartService) {
        List<Product> items = new ArrayList<>(cartService.viewCart(userId));
        if (items.isEmpty()) throw new IllegalArgumentException("Cart is empty");
        double totalPrice = cartService.calculateTotal(userId);
        Order order = new Order(nextOrderId++, userId, items, new Date(), totalPrice);

        userOrders.computeIfAbsent(userId, k -> new ArrayList<>()).add(order);
        cartService.clearCart(userId);
        return order;
    }

    public List<Order> getOrderHistory(int userId) {
        return Collections.unmodifiableList(userOrders.getOrDefault(userId, Collections.emptyList()));
    }
}