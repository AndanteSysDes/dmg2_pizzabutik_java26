package server.model.product;

import org.junit.jupiter.api.Test;
import shared.ProductSize;

import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    ProductFactory productFactory = new ProductFactory();

    @Test
    void testGetPizza(){
        Product product = productFactory.getProduct(ProductMenu.MARGHERITA, ProductSize.S);
        assertInstanceOf(Pizza.class,product);
    }

    @Test
    void testGetExtraProduct(){
        Product product = productFactory.getProduct(ProductMenu.COLA, ProductSize.S);
        assertInstanceOf(ExtraProduct.class,product);
    }

    @Test
    void testGetProductByMenuId() {
        Product product = productFactory.getProduct(1, ProductSize.S);

        assertInstanceOf(Pizza.class, product);
        assertEquals(ProductMenu.MARGHERITA, product.getType());
    }


}