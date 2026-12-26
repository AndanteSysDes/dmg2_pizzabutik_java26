package server.model.order;

import server.model.product.Product;

public class OrderItem {
    private final int orderId;
    private Product product;
    private int quantity;

    public OrderItem(int orderId, Product product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }

    public double calculatePrice() {
        return product.getPrice() * quantity;
    }
}
