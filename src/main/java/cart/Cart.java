package cart;

import products.Product;
import java.util.*;

public class Cart {
    private final int userId;
    private final Map<Integer, Product> items = new HashMap<>();

    public Cart(int userId) {
        this.userId = userId;
    }

    public int getUserId() { return userId; }

    public void addItem(Product product) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null");
        items.put(product.getId(), product);
    }

    public boolean removeItem(int productId) {
        return items.remove(productId) != null;
    }

    public Collection<Product> getItems() {
        return Collections.unmodifiableCollection(items.values());
    }

    public double getTotalPrice() {
        return items.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void clear() {
        items.clear();
    }
}