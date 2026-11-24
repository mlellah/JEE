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
    public String pay(BigDecimal amount, String customerPhone) {

        String reference = "BNK-" + UUID.randomUUID()
                .toString().substring(0, 8);

        System.out.println("Paiement Bankily simulé");
        System.out.println("Montant : " + amount);
        System.out.println("Téléphone : " + customerPhone);
        System.out.println("Référence : " + reference);

        return reference;
    }

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.BANKILY;
    }
}