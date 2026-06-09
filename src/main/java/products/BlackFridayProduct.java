package products;

public class BlackFridayProduct extends ProductDecorator {
    public BlackFridayProduct(Product product) {
        super(product);
    }

    @Override
    public double getPrice() {
        return product.getPrice() * 0.5; // 50% off for Black Friday
    }

    @Override
    public String toString() {
        return product.toString() + String.format(" [Black Friday! Final Price: %.2f]", getPrice());
    }
}
