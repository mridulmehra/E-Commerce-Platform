package products;

import java.util.List;
import java.util.stream.Collectors;

public class CategorySearchStrategy implements SearchStrategy {
    @Override
    public List<Product> search(List<Product> products, String query) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }
}