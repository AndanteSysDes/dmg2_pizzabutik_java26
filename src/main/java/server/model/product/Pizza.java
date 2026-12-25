package server.model.product;

import shared.ProductSize;

import java.util.List;

public class Pizza implements Product {
    private final ProductMenu type;
    private final String name;
    private final double basePrice;
    private final List<Ingredient> ingredients;
    private final ProductSize size;

    public Pizza(ProductMenu type, ProductSize size){

        this.type = type;
        this.name = type.getName();
        this.basePrice = type.getBasePrice();
        this.ingredients = type.getIngredients();
        this.size = size;

    }

    public ProductMenu getType() {
        return type;
    }
    public List<Ingredient> getIngredients() {
        return ingredients;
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
