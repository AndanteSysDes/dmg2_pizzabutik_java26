package server.model.order;

import shared.OrderStatus;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Order {
    private final int id;
    private OrderStatus status;
    private List<OrderItem> items;

    public Order(int id, OrderStatus status, List<OrderItem> items) {
        this.id = id;
        this.status = status;
        this.items = items;
    }

    public int getId() {
        return id;
    }

    synchronized public OrderStatus getStatus() {
        return status;
    }

    public void addOrderItem(OrderItem item) {
        Objects.requireNonNull(item, "Order's item must not be null.");
        items.add(item);
    }

    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (OrderItem item : items) {
            totalPrice += item.calculatePrice();
        }
        return totalPrice;
    }

    synchronized public boolean changeStatus(OrderStatus newStatus) {
        if (newStatus.compareTo(status) < 0) {
            return false;
        }
        status = newStatus;
        return true;
    }

    @Override
    synchronized public String toString() {
        String formattedItems = (items ==  null || items.isEmpty())
                ? " (none)"
                : items.stream()
                        .map(item -> " -" + item)
                        .collect(Collectors.joining(System.lineSeparator()));

        return "Order " + id + ", status = " + status
                + System.lineSeparator() + formattedItems;
    }
}
