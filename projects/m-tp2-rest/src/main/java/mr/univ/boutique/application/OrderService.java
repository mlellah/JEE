package mr.univ.boutique.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import mr.univ.boutique.domain.Cart;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

import java.time.Clock;
import java.time.LocalDateTime;

/** Cas d'utilisation « passer une commande ». */
@ApplicationScoped
public class OrderService {

    @Inject
    @Any
    Instance<PaymentService> payments;        // toutes les implémentations, quel que soit leur qualificateur

    @Inject
    Event<OrderPlaced> orderPlaced;

    @Inject
    Clock clock;                              // fourni par le producteur (séance 4)

    @Logged                                   // durée journalisée par LoggingInterceptor (séance 4)
    public Order place(Cart cart, PaymentMethod method, String phone) {
        if (cart.isEmpty()) throw new IllegalStateException("Panier vide");

        PaymentService payment = payments.select(new Payment.Literal(method)).get();
        String reference = payment.pay(phone, cart.total());

        Order order = Order.from(cart, method, reference, LocalDateTime.now(clock));
        orderPlaced.fire(new OrderPlaced(order, phone));   // OrderService ne connaît pas les observateurs
        return order;
    }
}
