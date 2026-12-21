package mr.univ.boutique.application;

import mr.univ.boutique.domain.Order;

/** Événement CDI publié quand une commande est validée. */
public record OrderPlaced(Order order, String phone) { }
