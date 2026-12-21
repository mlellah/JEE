package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.Payment;
import mr.univ.boutique.application.PaymentService;
import mr.univ.boutique.domain.PaymentMethod;

import java.math.BigDecimal;
import java.util.UUID;

@ApplicationScoped
@Payment(PaymentMethod.BANKILY)
public class BankilyPayment implements PaymentService {

    @Override
    public String pay(String phone, BigDecimal amount) {
        // Simulation : aucun appel réseau réel
        System.out.printf("[Bankily simulé] %s MRU débités sur le %s%n", amount, phone);
        return "BKL-" + UUID.randomUUID().toString().substring(0, 8);
    }
}
