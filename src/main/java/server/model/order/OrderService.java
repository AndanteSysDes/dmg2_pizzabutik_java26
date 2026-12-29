package server.model.order;

import server.model.product.Ingredient;
import server.model.product.Product;
import server.model.product.ProductFactory;
import server.model.product.ProductMenu;
import shared.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderService {
    private final ActiveOrderRepository repository;
    private final AtomicInteger nextOrderId;

    public OrderService(ActiveOrderRepository repository, int startingOrderId) {
        this.repository = Objects.requireNonNull(repository, "Active orders repository cannot be null");
        this.nextOrderId = new AtomicInteger(Math.max(1, startingOrderId));
    }

    public List<MenuResponseDTO> getMenu() {
        List<MenuResponseDTO> menu = new ArrayList<>();
        for (ProductMenu entry : ProductMenu.values()) {
            Map<ProductSize, Double> priceMap = new HashMap<>();
            for (ProductSize size : ProductSize.values()) {
                Product product = ProductFactory.getProduct(entry, size);
                if (product != null) {
                    priceMap.put(size, product.getPrice());
                }
            }
            List<String> ingredientNames = entry.getIngredients().stream()
                    .map(Ingredient::getName)
                    .toList();
            menu.add(new MenuResponseDTO(
                    entry.getMenuId(),
                    entry.getName(),
                    priceMap,
                    ingredientNames
            ));
        }
        return menu;
    }

    public Order createOrder(OrderRequestDTO orderRequest) {
        Objects.requireNonNull(orderRequest, "Order request cannot be null");
        List<OrderItemDTO> itemDTOs = orderRequest.data();
        if (itemDTOs == null || itemDTOs.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        int orderId = nextOrderId.getAndIncrement();
        Order order = new Order(orderId);

        for (OrderItemDTO itemDTO : itemDTOs) {
            Objects.requireNonNull(itemDTO, "OrderItemDTO cannot be null");
            if (itemDTO.quantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            Product product = ProductFactory.getProduct(itemDTO.menuId(), itemDTO.productSize());
            order.addOrderItem(new OrderItem(orderId, product, itemDTO.quantity()));
        }

        repository.addOrder(order);
        registerReceipt(order); // retry loop if not succeeded?
        return order;
    }

    public boolean registerReceipt(Order order) {
        return registerReceipt(order, order.calculateTotalPrice()) ;
    }

    public boolean registerReceipt(Order order, double orderPrice) {
        if (order == null) {
            return false;
        }
        return ReceiptRepository.INSTANCE.writeReceipt(order,orderPrice);
    }

    public Order getOrder(int orderId) {
        return repository.findOrder(orderId);
    }

    public List<Order> getActiveOrders() {
        return repository.getActiveOrders();
    }

    public boolean changeOrderStatus(int orderId, OrderStatus status) {
        if (status == null) {
            return false;
        }

        if (status == OrderStatus.CANCELLED) {
            return cancelOrder(orderId);
        }

        Order order = repository.findOrder(orderId);
        if (order == null || !order.changeStatus(status)) {
            return false;
        }

        if (status == OrderStatus.COMPLETED) {
            repository.deleteOrder(orderId);
        }
        return true;
    }

    private boolean cancelOrder(int orderId) {
        Order order = repository.findOrder(orderId);
        if (order == null) {
            return false;
        }

        double refund;
        synchronized (order) {
            if (!order.changeStatus(OrderStatus.CANCELLED)) {
                return false;
            }
            refund = -order.calculateTotalPrice();
        }
        repository.deleteOrder(orderId);
        registerReceipt(order, refund); // retry loop if not succeeded?
        return true;
    }


}
