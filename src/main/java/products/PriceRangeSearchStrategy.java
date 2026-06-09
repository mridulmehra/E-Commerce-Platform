package products;

import java.util.List;
import java.util.stream.Collectors;

public class PriceRangeSearchStrategy implements SearchStrategy {
    private final double min;
    private final double max;

    public PriceRangeSearchStrategy(double min, double max) {
        this.min = min;
        this.max = max;
    }

    @Override
    public List<Product> search(List<Product> products, String query) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }
}