package server.model.product;

import shared.ProductSize;

public interface Product {

    ProductMenu getType();
    double getPrice();
    ProductSize getSize();

}
