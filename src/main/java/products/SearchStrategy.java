package products;

import java.util.List;

public interface SearchStrategy {
    List<Product> search(List<Product> products, String query);
}

