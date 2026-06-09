package orders;

import products.Product;
import java.util.*;

public class Order {
    private final int orderId;
    private final int userId;
    private final List<Product> items;
    private final Date orderDate;
    private final double totalPrice;

    public Order(int orderId, int userId, List<Product> items, Date orderDate, double totalPrice) {
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Order must have items");
        if (orderDate == null) throw new IllegalArgumentException("Order date required");
        if (totalPrice < 0) throw new IllegalArgumentException("Total price must be positive");
        this.orderId = orderId;
        this.userId = userId;
        this.items = new ArrayList<>(items);
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
    }

    public int getOrderId() { return orderId; }
    public int getUserId() { return userId; }
    public List<Product> getItems() { return Collections.unmodifiableList(items); }
    public Date getOrderDate() { return new Date(orderDate.getTime()); }
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return String.format("Order{orderId=%d, userId=%d, items=%s, orderDate=%s, totalPrice=%.2f}",
                orderId, userId, items, orderDate, totalPrice);
    }
}