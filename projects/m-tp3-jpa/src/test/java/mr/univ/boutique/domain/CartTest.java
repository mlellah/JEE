package mr.univ.boutique.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    private static final Product TEA = new Product(1L, "Thé vert 500 g", new BigDecimal("180.00"), 100);
    private static final Product DATES = new Product(2L, "Dattes 1 kg", new BigDecimal("450"), 10);

    @Test
    void totalIncludesSixteenPercentVat() {
        Cart cart = new Cart();
        cart.add(TEA, 2);

        assertEquals(new BigDecimal("360.00"), cart.subtotal());
        assertEquals(new BigDecimal("57.60"), cart.vat());
        assertEquals(new BigDecimal("417.60"), cart.total());
    }

    @Test
    void addingSameProductTwiceAccumulatesQuantities() {
        Cart cart = new Cart();
        cart.add(TEA, 1);
        cart.add(TEA, 2);
        cart.add(DATES, 1);

        assertEquals(4, cart.itemCount());
        assertEquals(3, cart.items().get(TEA));
        assertEquals(new BigDecimal("990.00"), cart.subtotal());
    }

    @Test
    void rejectsZeroOrNegativeQuantity() {
        Cart cart = new Cart();
        assertThrows(IllegalArgumentException.class, () -> cart.add(DATES, 0));
        assertThrows(IllegalArgumentException.class, () -> cart.add(DATES, -1));
    }

    @Test
    void newCartIsEmpty() {
        Cart cart = new Cart();
        assertTrue(cart.isEmpty());
        assertEquals(new BigDecimal("0.00"), cart.total());
    }

    @Test
    void orderCannotBeCreatedFromEmptyCart() {
        assertThrows(IllegalStateException.class,
                () -> Order.from(new Cart(), PaymentMethod.BANKILY, "REF", java.time.LocalDateTime.now()));
    }
}
