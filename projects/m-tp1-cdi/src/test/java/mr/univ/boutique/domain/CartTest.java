
package mr.univ.boutique.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    private Cart cart;
    private Product product;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        product = new Product(
                "P001",
                "Clavier",
                new BigDecimal("100.00"),
                10
        );
    }

    @Test
    void shouldBeEmptyWhenCreated() {
        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldAddProductToCart() {
        cart.add(product, 2);

        assertFalse(cart.isEmpty());
        assertEquals(new BigDecimal("200.00"), cart.subtotal());
    }

    @Test
    void shouldCalculateVat() {
        cart.add(product, 2);

        assertEquals(new BigDecimal("32.0000"), cart.vat());
    }

    @Test
    void shouldCalculateTotalIncludingVat() {
        cart.add(product, 2);

        assertEquals(new BigDecimal("232.0000"), cart.total());
    }

    @Test
    void shouldAccumulateQuantityOfSameProduct() {
        cart.add(product, 2);
        cart.add(product, 3);

        assertEquals(new BigDecimal("500.00"), cart.subtotal());
    }
}
