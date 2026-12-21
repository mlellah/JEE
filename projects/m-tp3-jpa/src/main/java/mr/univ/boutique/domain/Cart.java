package mr.univ.boutique.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Le panier : produits et quantités. Montants en MRU, toujours avec 2 décimales. */
public class Cart implements Serializable {

    private static final BigDecimal VAT_RATE = new BigDecimal("0.16");

    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        Objects.requireNonNull(product, "Le produit est obligatoire");
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive : " + quantity);
        }
        items.merge(product, quantity, Integer::sum);   // même produit ajouté deux fois → quantités cumulées
    }

    /** Total hors taxes. */
    public BigDecimal subtotal() {
        return items.entrySet().stream()
                .map(e -> e.getKey().price().multiply(BigDecimal.valueOf(e.getValue())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /** TVA (16 %). */
    public BigDecimal vat() {
        return subtotal().multiply(VAT_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    /** Total toutes taxes comprises. */
    public BigDecimal total() {
        return subtotal().add(vat());
    }

    public int itemCount() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public Map<Product, Integer> items() {
        return Collections.unmodifiableMap(items);
    }

    public void clear() {
        items.clear();
    }
}
