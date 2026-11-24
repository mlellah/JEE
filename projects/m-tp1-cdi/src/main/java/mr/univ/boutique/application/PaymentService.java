
package mr.univ.boutique.application;

import java.math.BigDecimal;

import mr.univ.boutique.domain.PaymentMethod;

public interface PaymentService {

    String pay(BigDecimal amount, String customerPhone);

    PaymentMethod getPaymentMethod();
}
