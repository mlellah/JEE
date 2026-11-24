package mr.univ.boutique.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public record Product(
        String id,
        String name,
        BigDecimal price,
        int stock
) implements Serializable {
}