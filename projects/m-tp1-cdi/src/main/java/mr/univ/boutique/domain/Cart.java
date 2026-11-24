package mr.univ.boutique.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Cart implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final BigDecimal VAT_RATE = new BigDecimal("0.16");

    private final Map<Product, Integer> items = new HashMap<>();

    public void add(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Le produit est obligatoire.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }

        items.merge(product, quantity, Integer::sum);
    }

    public BigDecimal subtotal() {
        return items.entrySet().stream()
                .map(entry -> entry.getKey().price()
                        .multiply(BigDecimal.valueOf(entry.getValue())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal vat() {
        return subtotal().multiply(VAT_RATE);
    }

    public BigDecimal total() {
        return subtotal().add(vat());
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}