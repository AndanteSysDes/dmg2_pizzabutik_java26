package server.model.order;

import shared.OrderStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ActiveOrderRepository {
    private final Map<Integer,Order> orders = new ConcurrentHashMap<>();

    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        Order existing = orders.putIfAbsent(order.getId(), order);
        if (existing != null) {
            throw new IllegalStateException("Order already exists with id: " + order.getId());
        }
    }

    public void deleteOrder(int orderId) {
        orders.remove(orderId);
    }

    public void deleteOrder(Order order) {
        if (order == null) {
            return;
        }
        orders.remove(order.getId(), order);
    }

    public Order findOrder(int orderId) {
        return orders.get(orderId);
    }

    public boolean changeOrderStatus(int orderId, OrderStatus status) {
        if (status == null) {
            return  false;
        }
        Order order = orders.get(orderId);
        if (order == null) {
            return false;
        }
        return order.changeStatus(status);
    }

    public List<Order> getActiveOrders() {
        return orders.values().stream()
                .sorted(Comparator.comparingInt(Order::getId))
                .toList();
    }

    @Override
    public String toString() {
        List<Order> snapshot = getActiveOrders();
        if (snapshot.isEmpty()) {
            return "ActiveOrderRepository (0 active orders)";
        }

        StringBuilder sb = new StringBuilder("ActiveOrderRepository (")
                .append(snapshot.size())
                .append(" active orders):");
        for (Order order : snapshot) {
            sb.append(System.lineSeparator())
                    .append("   ")
                    .append(order);
        }

        return sb.toString();
    }

}
