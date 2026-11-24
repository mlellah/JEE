
package mr.univ.boutique.application;

import mr.univ.boutique.domain.Product;

import java.util.List;
import java.util.Optional;

public interface Catalog {

    List<Product> findAll();

    Optional<Product> findById(String id);
}
