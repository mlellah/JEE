package mr.univ.boutique.web;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import mr.univ.boutique.domain.Cart;
import mr.univ.boutique.domain.Product;

import java.io.Serializable;

/** Un panier par utilisateur (session HTTP). Serializable : la session peut être sauvegardée par le serveur. */
@SessionScoped
public class SessionCart implements Serializable {

    private final Cart cart = new Cart();

    @PostConstruct
    void init() {
        System.out.println("SessionCart créé : " + this);
    }

    public void add(Product product, int quantity) {
        cart.add(product, quantity);
    }

    public Cart cart() {
        return cart;
    }

    public void clear() {
        cart.clear();
    }
}
