package products;

import java.util.List;
import java.util.stream.Collectors;

public class NameSearchStrategy implements SearchStrategy {
    @Override
    public List<Product> search(List<Product> products, String query) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }
}