package server.model.order;

import shared.OrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Order {
    private final int id;
    private OrderStatus status;
    private final List<OrderItem> items;

    public Order(int id) {
        this.id = id;
        this.status = OrderStatus.ORDERED;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public synchronized List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public synchronized OrderStatus getStatus() {
        return status;
    }

    public synchronized void addOrderItem(OrderItem item) {
        Objects.requireNonNull(item, "Order's item must not be null.");
        items.add(item);
    }

    public synchronized double calculateTotalPrice() {
        double totalPrice = 0;
        for (OrderItem item : items) {
            totalPrice += item.calculatePrice();
        }
        return totalPrice;
    }

    public synchronized boolean changeStatus(OrderStatus newStatus) {
        if (newStatus == null || status == null) {
            return false;
        }
        if (status == OrderStatus.COMPLETED || status == OrderStatus.CANCELLED) {
            return false;
        }
        if (newStatus.compareTo(status) < 0) {
            return false;
        }
        status = newStatus;
        return true;
    }

    @Override
    public synchronized String toString() {
        String formattedItems = (items ==  null || items.isEmpty())
                ? " (none)"
                : items.stream()
                        .map(item -> " -" + item)
                        .collect(Collectors.joining(System.lineSeparator()));

        return "Order " + id + ", status = " + status
                + System.lineSeparator() + formattedItems;
    }
}
