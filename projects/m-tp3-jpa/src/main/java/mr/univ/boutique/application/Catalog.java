package mr.univ.boutique.application;

import mr.univ.boutique.domain.Product;

import java.util.List;
import java.util.Optional;

/** Port : accès au catalogue. L'implémentation change (mémoire, JPA) sans toucher au reste. */
public interface Catalog {

    List<Product> findAll();

    Optional<Product> findById(long id);

    /** Ajoute un produit et le renvoie avec son identifiant. */
    Product add(Product product);

    /** Remplace le produit de même id ; false s'il n'existe pas. */
    boolean update(Product product);

    /** Supprime le produit ; false s'il n'existe pas. */
    boolean delete(long id);
}
