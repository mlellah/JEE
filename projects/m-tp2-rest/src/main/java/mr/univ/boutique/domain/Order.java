package mr.univ.boutique.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Une commande validée.
 * number : numéro unique montré au client (SMS, reçu) ; paymentReference : référence renvoyée par le paiement.
 */
public record Order(String number, LocalDateTime date, BigDecimal total,
                    PaymentMethod paymentMethod, String paymentReference) {

    public static Order from(Cart cart, PaymentMethod method, String paymentReference, LocalDateTime date) {
        if (cart.isEmpty()) throw new IllegalStateException("Panier vide");
        String number = "CMD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new Order(number, date, cart.total(), method, paymentReference);
    }
}
