package server.model.product;

import org.junit.jupiter.api.Test;
import shared.ProductSize;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void testGetName() {
        Pizza pizza = new Pizza(ProductMenu.MARGHERITA, ProductSize.S);

        assertEquals(ProductMenu.MARGHERITA, pizza.getType());
    }

    @Test
    void testGetPrice() {
       Pizza pizza = new Pizza(ProductMenu.MARGHERITA, ProductSize.S);
       assertEquals(85.0, pizza.getPrice());

    }

    @Test
    void testGetSize() {
        Pizza pizza = new Pizza(ProductMenu.MARGHERITA, ProductSize.S);

        assertEquals(ProductSize.S, pizza.getSize());
    }
}