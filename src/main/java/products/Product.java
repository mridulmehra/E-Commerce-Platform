package products;

public class Product {
    private final int id;
    private String name;
    private String category;
    private double price;

    public Product(int id, String name, String category, double price) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");
        if (category == null || category.isEmpty()) throw new IllegalArgumentException("Category required");
        if (price < 0) throw new IllegalArgumentException("Price must be positive");
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    public void setName(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");
        this.name = name;
    }
    public void setCategory(String category) {
        if (category == null || category.isEmpty()) throw new IllegalArgumentException("Category required");
        this.category = category;
    }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price must be positive");
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }
}