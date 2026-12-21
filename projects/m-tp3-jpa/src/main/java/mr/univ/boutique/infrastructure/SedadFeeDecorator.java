package mr.univ.boutique.infrastructure;

import jakarta.annotation.Priority;
import jakarta.decorator.Decorator;
import jakarta.decorator.Delegate;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import mr.univ.boutique.application.Payment;
import mr.univ.boutique.application.PaymentService;
import mr.univ.boutique.domain.PaymentMethod;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Décorateur : ajoute 1 % de frais aux paiements Sedad, sans modifier SedadPayment. */
@Decorator
@Priority(Interceptor.Priority.APPLICATION)
public abstract class SedadFeeDecorator implements PaymentService {

    private static final BigDecimal FEE = new BigDecimal("1.01");

    @Inject
    @Delegate
    @Payment(PaymentMethod.SEDAD)
    PaymentService delegate;

    @Override
    public String pay(String phone, BigDecimal amount) {
        BigDecimal withFee = amount.multiply(FEE).setScale(2, RoundingMode.HALF_UP);
        System.out.printf("[Frais Sedad] %s MRU → %s MRU%n", amount, withFee);
        return delegate.pay(phone, withFee);
    }
}
