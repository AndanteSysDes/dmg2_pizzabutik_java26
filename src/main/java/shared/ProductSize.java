package shared;

public enum ProductSize {
    S("Liten",1.0),
    M("Mellan", 1.25),
    L("Stor",1.5);

    private final String name;
    private final double sizePrice;

    ProductSize(String name, double sizePrice) {
        this.name = name;
        this.sizePrice = sizePrice;
    }

    public String getName() {
        return name;
    }

    public double getSizePrice() {
        return sizePrice;
    }

}
