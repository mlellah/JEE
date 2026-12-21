package mr.univ.boutique.infrastructure;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.Catalog;
import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Catalogue en mémoire : une seule instance pour toute l'application. */
//@ApplicationScoped
public class InMemoryCatalog implements Catalog {

    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(5);   // les 5 produits de départ ont les id 1 à 5

    @PostConstruct
    void init() {
        System.out.println("InMemoryCatalog créé : " + this);
        put(new Product(1L, "Thé vert 500 g", new BigDecimal("180.00"), 100));
        put(new Product(2L, "Dattes Medjool 1 kg", new BigDecimal("450.00"), 40));
        put(new Product(3L, "Gomme arabique 1 kg", new BigDecimal("350.00"), 20));
        put(new Product(4L, "Melhfa en coton", new BigDecimal("1200.00"), 15));
        put(new Product(5L, "Encens (bkhour) 100 g", new BigDecimal("250.00"), 60));
    }

    private void put(Product p) {
        products.put(p.id(), p);
    }

    @Override
    public List<Product> findAll() {
        List<Product> all = new ArrayList<>(products.values());
        all.sort((a, b) -> Long.compare(a.id(), b.id()));
        return all;
    }

    @Override
    public Optional<Product> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public Product add(Product product) {
        Product created = product.withId(nextId.incrementAndGet());
        put(created);
        return created;
    }

    @Override
    public boolean update(Product product) {
        return products.replace(product.id(), product) != null;
    }

    @Override
    public boolean delete(long id) {
        return products.remove(id) != null;
    }
}
