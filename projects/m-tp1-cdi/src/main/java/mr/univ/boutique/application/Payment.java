
package mr.univ.boutique.application;

import jakarta.enterprise.util.AnnotationLiteral;
import jakarta.inject.Qualifier;
import mr.univ.boutique.domain.PaymentMethod;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Qualifier
@Retention(RUNTIME)
@Target({FIELD, PARAMETER, TYPE, METHOD})
public @interface Payment {

    PaymentMethod value();

    class Literal extends AnnotationLiteral<Payment> implements Payment {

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
