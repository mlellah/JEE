package mr.univ.boutique.application;

import java.math.BigDecimal;

/** Port : un moyen de paiement. Renvoie la référence de la transaction. */
public interface PaymentService {

    String pay(String phone, BigDecimal amount);
}
