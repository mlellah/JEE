
package mr.univ.boutique.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Order(
        String number,
        LocalDateTime date,
        BigDecimal total,
        PaymentMethod paymentMethod,
        String paymentReference
) {
}
