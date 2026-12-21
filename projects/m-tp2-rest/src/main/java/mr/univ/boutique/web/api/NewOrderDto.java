package mr.univ.boutique.web.api;

import mr.univ.boutique.domain.PaymentMethod;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public class NewOrderDto {
    @NotNull
    @Pattern(regexp = "[234]\\d{7}", message = "numéro mauritanien à 8 chiffres attendu")
    public String phone;
    @NotNull
    public PaymentMethod paymentMethod; // "BANKILY" → PaymentMethod.BANKILY automatiquement
    @NotEmpty
    @Valid // valide aussi CHAQUE ligne
    public List<Line> lines;

    public static class Line {
        @NotNull
        public Long productId;
       @Positive
        public int quantity;
    }
}
