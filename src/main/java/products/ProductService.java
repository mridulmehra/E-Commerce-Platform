package products;

import common.ValidationException;
import java.util.*;

public class ProductService {
    private final Map<Integer, Product> products = new HashMap<>();
    private int nextId = 1;

    public Product addProduct(String name, String category, double price) {
        try {
            Product product = ProductFactory.createProduct(nextId++, name, category, price);
            products.put(product.getId(), product);
            return product;
        } catch (IllegalArgumentException e) {
            throw new ValidationException(e.getMessage());
        }
    }

    public void updateProduct(int id, String name, String category, double price) {
        Product product = products.get(id);
        if (product == null) throw new ValidationException("Product not found");
        try {
            product.setName(name);
            product.setCategory(category);
            product.setPrice(price);
        } catch (IllegalArgumentException e) {
            throw new ValidationException(e.getMessage());
        }
    }

    public void deleteProduct(int id) {
        if (!products.containsKey(id)) throw new ValidationException("Product not found");
        products.remove(id);
    }

    public Product getProduct(int id) {
        Product product = products.get(id);
        if (product == null) throw new ValidationException("Product not found");
        return product;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public List<Product> search(SearchStrategy strategy, String query) {
        return strategy.search(getAllProducts(), query);
    }

    public List<Product> searchByPriceRange(double min, double max) {
        return new PriceRangeSearchStrategy(min, max).search(getAllProducts(), "");
    }
}