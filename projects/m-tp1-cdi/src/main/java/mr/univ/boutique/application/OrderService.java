package mr.univ.boutique.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

import mr.univ.boutique.domain.Cart;
import mr.univ.boutique.domain.Order;
import mr.univ.boutique.domain.PaymentMethod;

import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class OrderService {

    @Inject
    @Payment(PaymentMethod.BANKILY)
    private PaymentService bankily;

    @Inject
    @Payment(PaymentMethod.MASRIVI)
    private PaymentService masrivi;

    @Inject
    @Payment(PaymentMethod.SEDAD)
    private PaymentService sedad;

    @Inject
    private Event<OrderPlaced> orderPlacedEvent;

    public Order placeOrder(Cart cart, PaymentMethod method, String customerPhone) {

        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Le panier est vide.");
        }

        PaymentService paymentService = switch (method) {
            case BANKILY -> bankily;
            case MASRIVI -> masrivi;
            case SEDAD -> sedad;
        };

        String reference = paymentService.pay(cart.total(), customerPhone);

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