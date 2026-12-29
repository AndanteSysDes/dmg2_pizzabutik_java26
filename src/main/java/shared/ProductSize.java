package shared;


public enum ProductSize {

    S("Liten"),
    M("Mellan"),
    L("Stor");

    private final String name;

    ProductSize(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }


}
