package shared;

public record OrderItemDTO(
        int orderId,
        OrderStatus orderStatus,
        int quantity
) {}
