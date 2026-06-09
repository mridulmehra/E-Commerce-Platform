package products;

import products.Product;
import products.ProductDecorator;

public class DiscountedProduct extends ProductDecorator {
    private final double discountPercent;

    public DiscountedProduct(Product product, double discountPercent) {
        super(product);
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("Discount must be 0-100%");
        this.discountPercent = discountPercent;
    }

    @Override
    public double getPrice() {
        return product.getPrice() * (1 - discountPercent / 100);
    }

    @Override
    public String toString() {
        return product.toString() + String.format(" [Discount: %.2f%%, Final Price: %.2f]", discountPercent, getPrice());
    }
}