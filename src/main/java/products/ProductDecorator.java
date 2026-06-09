package products;

public abstract class ProductDecorator extends Product {
    protected final Product product;

    public ProductDecorator(Product product) {
        super(product.getId(), product.getName(), product.getCategory(), product.getPrice());
        this.product = product;
    }

    @Override
    public abstract double getPrice();

    @Override
    public String toString() {
        return product.toString();
    }
}


