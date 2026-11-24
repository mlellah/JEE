
package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class InMemoryCatalog implements Catalog {

    private final Map<String, Product> products = Map.of(
            "P001", new Product("P001", "Clavier", new BigDecimal("100.00"), 10),
            "P002", new Product("P002", "Souris", new BigDecimal("50.00"), 20),
            "P003", new Product("P003", "Écran", new BigDecimal("1500.00"), 5)
    );

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }
}
