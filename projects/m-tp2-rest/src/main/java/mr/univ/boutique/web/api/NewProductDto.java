package mr.univ.boutique.web.api;

import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;

import jakarta.validation.constraints.* ;

/** Corps JSON reçu en POST et PUT : {"name": "...", "price": 350, "stock": 20} */
public class NewProductDto {

    // TODO S6-6 : contraintes Bean Validation (jakarta.validation.constraints.*) :
    //   name  : obligatoire, non vide, 120 caractères maximum   → @NotBlank @Size(max = 120)
    //   price : obligatoire, positif ou nul                       → @NotNull @PositiveOrZero
    //   stock : positif ou nul                                     → @PositiveOrZero
    // puis ajoutez @Valid devant le paramètre NewProductDto dans ProductResource (POST et PUT).

    @NotBlank @Size(max = 120)
    public String name;

    @NotNull @PositiveOrZero
    public BigDecimal price;

    @PositiveOrZero
    public int stock;

    public Product toDomain() {
        return new Product(null, name, price, stock);
    }
}
