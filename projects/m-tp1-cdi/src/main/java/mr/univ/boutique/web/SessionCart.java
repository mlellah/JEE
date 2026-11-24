package mr.univ.boutique.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import mr.univ.boutique.domain.Cart;

import java.io.Serializable;

@Named
@SessionScoped
public class SessionCart implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Cart cart = new Cart();

    public Cart getCart() {
        return cart;
    }

    public void add(mr.univ.boutique.domain.Product product, int quantity) {
        cart.add(product, quantity);
    }
}