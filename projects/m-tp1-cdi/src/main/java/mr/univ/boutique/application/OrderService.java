package mr.univ.boutique.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.enterprise.inject.Any;
import jakarta.inject.Inject;

import mr.univ.boutique.domain.Cart;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.enterprise.inject.Instance;



@ApplicationScoped
public class OrderService {

    @Inject
    @Any
    Instance<PaymentService> payments;

    @Inject
    private Event<OrderPlaced> orderPlacedEvent;

    public Order placeOrder(Cart cart, PaymentMethod method, String customerPhone) {

        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Le panier est vide.");
        }

        PaymentService payment = payments.select(new Payment.Literal(method)).get();

        String reference = payment.pay(cart.total(), customerPhone);

        Order order = new Order(
                "CMD-" + UUID.randomUUID().toString().substring(0, 8),
                LocalDateTime.now(),
                cart.total(),
                method,
                reference
        );

        orderPlacedEvent.fire(new OrderPlaced(order));

        return order;
    }
}