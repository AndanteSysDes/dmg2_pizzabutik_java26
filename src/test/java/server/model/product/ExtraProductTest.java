package server.model.product;

import org.junit.jupiter.api.Test;
import shared.ProductSize;

import static org.junit.jupiter.api.Assertions.*;

class ExtraProductTest {

    @Test
    void testGetName() {
        ExtraProduct product = new ExtraProduct(ProductMenu.COLA, ProductSize.S);

        assertEquals("Cola", product.getName());
    }

    @Test
    void testGetPrice() {
        ExtraProduct product = new ExtraProduct(ProductMenu.COLA, ProductSize.S);

        assertEquals(25.0, product.getPrice());
    }

    @Test
    void testGetSize() {
        ExtraProduct product = new ExtraProduct(ProductMenu.COLA, ProductSize.S);

        assertEquals(ProductSize.S, product.getSize());
    }

}