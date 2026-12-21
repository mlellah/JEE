package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.Payment;
import mr.univ.boutique.application.PaymentService;
import mr.univ.boutique.domain.PaymentMethod;

import java.math.BigDecimal;
import java.util.UUID;

@ApplicationScoped
@Payment(PaymentMethod.SEDAD)
public class SedadPayment implements PaymentService {

    @Override
    public String pay(String phone, BigDecimal amount) {
        System.out.printf("[Sedad simulé] %s MRU débités sur le %s%n", amount, phone);
        return "SDD-" + UUID.randomUUID().toString().substring(0, 8);
    }
}
