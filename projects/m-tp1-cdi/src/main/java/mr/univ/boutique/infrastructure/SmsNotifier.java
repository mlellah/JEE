package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import mr.univ.boutique.application.OrderPlaced;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class SmsNotifier {

    public void onOrderPlaced(@Observes OrderPlaced event) {

        System.out.println("Notification SMS simulée");
        System.out.println("Commande : " + event.order().number());
        System.out.println("Montant : " + event.order().total());
        System.out.println("Paiement : " + event.order().paymentMethod());
    }
}