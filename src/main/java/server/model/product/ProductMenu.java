package server.model.product;
import java.util.List;
import static server.model.product.Ingredient.*;

public enum ProductMenu {

    MARGHERITA(1 ,"Margherita", 95, false , TOMATO_SAUCE, CHEESE),

    VESUVIO(2 ,"Vesuvio", 105, false , TOMATO_SAUCE, CHEESE, HAM),

    HAWAII(3 ,"Hawaii", 110, false , TOMATO_SAUCE, CHEESE, HAM, PINEAPPLE),

    CAPRICCIOSA(4 , "Capricciosa", 110, false , TOMATO_SAUCE, CHEESE, HAM, MUSHROOM),

    VEGETARIANA(5 ,"Vegetariana", 105, false , TOMATO_SAUCE, CHEESE, PAPRIKA, MUSHROOM, ONION, OLIVES),

    FRENCH_FRIES(6, "Pommes", 35, true),
    COLA(7, "Cola", 25, true),
    FANTA(8, "Fanta", 20, true),
    SPRITE(9, "Sprite", 20, true),
    WATER(10, "Vatten", 15, true);


    private final int menuId;
    private final String name;
    private final double basePrice;
    private final boolean extra;
    private final List<Ingredient> ingredients;

    ProductMenu(int menuId, String name, double basePrice, boolean extra, Ingredient... ingredients) {
        this.menuId = menuId;
        this.name = name;
        this.basePrice = basePrice;
        this.extra = extra;
        this.ingredients = List.of(ingredients);
    }

    public int getMenuId() {
        return menuId;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public boolean isExtra() {
        return extra;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public static ProductMenu productMenuById(int menuId) {
        for (ProductMenu product : ProductMenu.values()) {
            if (product.menuId == menuId) {
                return product;
            }
        }
        throw new IllegalArgumentException("Ogiltigt menuId: " + menuId);
    }


}
