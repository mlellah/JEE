package mr.univ.boutique.web.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import mr.univ.boutique.domain.PaymentMethod;

import java.util.List;

/**
 * Corps de POST /api/orders :
 * {"phone": "22123456", "paymentMethod": "BANKILY", "lines": [{"productId": 1, "quantity": 2}]}
 */
public class NewOrderDto {

    @NotNull
    @Pattern(regexp = "[234]\\d{7}", message = "numéro mauritanien à 8 chiffres attendu")
    public String phone;

    @NotNull
    public PaymentMethod paymentMethod;

    @NotEmpty
    @Valid                       // validation en cascade de chaque ligne
    public List<Line> lines;

    public static class Line {
        @NotNull
        public Long productId;

        @Positive
        public int quantity;
    }
}
