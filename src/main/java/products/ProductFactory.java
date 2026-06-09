package products;

public class ProductFactory {
    public static Product createProduct(int id, String name, String category, double price) {
        return new Product(id, name, category, price);
    }
}