package mr.univ.boutique.application;

import jakarta.enterprise.util.AnnotationLiteral;
import jakarta.inject.Qualifier;
import mr.univ.boutique.domain.PaymentMethod;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Qualificateur : désigne l'implémentation de PaymentService d'un moyen de paiement. */
@Qualifier
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
public @interface Payment {

    PaymentMethod value();

    /** Construit l'annotation à l'exécution : new Payment.Literal(PaymentMethod.SEDAD) */
    final class Literal extends AnnotationLiteral<Payment> implements Payment {
        private final PaymentMethod value;

        public Literal(PaymentMethod value) {
            this.value = value;
        }

        @Override
        public PaymentMethod value() {
            return value;
        }
    }
}
