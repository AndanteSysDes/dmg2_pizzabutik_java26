package server.model.product;

import shared.ProductSize;

public interface Product {
    String getName();
    double getPrice();
    ProductSize getSize();
}
