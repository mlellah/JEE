package mr.univ.boutique.web.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

public record OrderDto(String number, LocalDateTime date, BigDecimal total,
        PaymentMethod paymentMethod, String paymentReference) {
    public static OrderDto from(Order o) {
        return new OrderDto(o.number(), o.date(), o.total(), o.paymentMethod(),
                o.paymentReference());
    }
}