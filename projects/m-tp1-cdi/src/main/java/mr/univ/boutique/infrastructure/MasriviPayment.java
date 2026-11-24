package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.Payment;
import mr.univ.boutique.application.PaymentService;
import mr.univ.boutique.domain.PaymentMethod;

import java.math.BigDecimal;
import java.util.UUID;

@ApplicationScoped
@Payment(PaymentMethod.MASRIVI)
public class MasriviPayment implements PaymentService {

    @Override
    public String pay(BigDecimal amount, String customerPhone) {

        String reference = "MSV-" + UUID.randomUUID()
                .toString().substring(0, 8);

        System.out.println("Paiement Masrivi simulé");
        System.out.println("Montant : " + amount);
        System.out.println("Téléphone : " + customerPhone);
        System.out.println("Référence : " + reference);

        return reference;
    }

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.MASRIVI;
    }
}