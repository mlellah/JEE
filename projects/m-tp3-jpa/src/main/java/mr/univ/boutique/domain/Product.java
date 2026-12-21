package mr.univ.boutique.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/** Un produit du catalogue. Java pur : aucune annotation Jakarta dans le domaine. */
public record Product(Long id, String name, BigDecimal price, int stock) implements Serializable {

    public Product {
        Objects.requireNonNull(name, "Le nom est obligatoire");
        Objects.requireNonNull(price, "Le prix est obligatoire");
        if (price.signum() < 0) throw new IllegalArgumentException("Prix négatif : " + price);
        if (stock < 0) throw new IllegalArgumentException("Stock négatif : " + stock);
    }

    /** Copie du produit avec un nouvel identifiant (attribué par le catalogue). */
    public Product withId(long newId) {
        return new Product(newId, name, price, stock);
    }
}
