package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import mr.univ.boutique.application.OrderPlaced;

/** Observateur : réagit à chaque commande validée, sans que OrderService le connaisse. */
@ApplicationScoped
public class SmsNotifier {

    void onOrderPlaced(@Observes OrderPlaced event) {
        System.out.printf("[SMS simulé → %s] Votre commande %s de %s MRU est confirmée.%n",
                event.phone(), event.order().number(), event.order().total());
    }
}
