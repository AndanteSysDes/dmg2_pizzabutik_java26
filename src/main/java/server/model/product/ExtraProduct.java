package server.model.product;

import shared.ProductSize;

public class ExtraProduct implements Product{
    private ProductMenu type;
    private String name;
    private double basePrice;
    private ProductSize size;

    public ExtraProduct(ProductMenu type, ProductSize size) {
        this.type = type;
        this.name = type.getName();
        this.basePrice = type.getBasePrice();
        this.size = size;
    }

    public ProductMenu getType() {
        return type;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public ProductSize getSize() {
        return size;
    }

    @Override
    public double getPrice() {
        return basePrice * size.getSizePrice();
    }


}
