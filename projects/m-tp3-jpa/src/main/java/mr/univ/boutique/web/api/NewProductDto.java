package mr.univ.boutique.web.api;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import mr.univ.boutique.domain.Product;

import java.math.BigDecimal;

/** Corps JSON reçu en POST et PUT, validé par Bean Validation (@Valid dans la ressource). */
public class NewProductDto {

    @NotBlank
    @Size(max = 120)
    public String name;

    @NotNull
    @PositiveOrZero
    @Digits(integer = 8, fraction = 2)
    public BigDecimal price;

    @PositiveOrZero
    public int stock;

    public Product toDomain() {
        return new Product(null, name, price, stock);
    }
}
