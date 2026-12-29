package server.model.product;

import shared.ProductSize;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Pizza implements Product {
    private final ProductMenu type;
    private final String name;
    private final double basePrice;
    private final List<Ingredient> ingredients;
    private final ProductSize size;

    private static final Map<ProductSize, Integer> prices = new HashMap<>();

    static {
        prices.put(ProductSize.S,-10);
        prices.put(ProductSize.M, 0);
        prices.put(ProductSize.L,10);
    }


    public Pizza(ProductMenu type, ProductSize size){

        this.type = type;
        this.name = type.getName();
        this.basePrice = type.getBasePrice();
        this.ingredients = type.getIngredients();
        this.size = size;

    }


    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public ProductMenu getType() {
        return type;
    }

    @Override
    public ProductSize getSize() {
        return size;
    }

    @Override
    public double getPrice() {

        return basePrice + prices.get(size);
    }
}
