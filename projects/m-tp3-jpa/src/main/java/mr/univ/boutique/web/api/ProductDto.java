package mr.univ.boutique.web.api;

import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;

/** Représentation JSON d'un produit (sortie). On n'expose jamais directement le domaine. */
public record ProductDto(Long id, String name, BigDecimal price, int stock) {

    public static ProductDto from(Product p) {
        return new ProductDto(p.id(), p.name(), p.price(), p.stock());
    }
}
