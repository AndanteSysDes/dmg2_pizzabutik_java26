package server.model.product;

public enum Ingredient {

    TOMATO_SAUCE("Tomatsås", 5),
    CHEESE("Ost", 10),
    HAM("Skinka", 15),
    PEPPERONI("Pepperoni", 15),
    KEBAB("Kebabkött", 20),
    BACON("Bacon", 15),
    SHRIMP("Räkor", 20),
    MUSSELS("Musslor", 20),
    MUSHROOM("Champinjoner", 10),
    PINEAPPLE("Ananas", 10),
    ONION("Lök", 5),
    PAPRIKA("Paprika", 8),
    OLIVES("Oliver", 8),
    ARTICHOKE("Kronärtskocka", 12),
    FETA("Fetaost", 12),
    ARUGULA("Rucola", 8);

    private final String name;
    private final double addPrice;

    Ingredient(String name, double addPrice) {
        this.name = name;
        this.addPrice = addPrice;
    }
    public String getName() {
        return name;
    }
    public double getAddPrice() {
        return addPrice;
    }


}
