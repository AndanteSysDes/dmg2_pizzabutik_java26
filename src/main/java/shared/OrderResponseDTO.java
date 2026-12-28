package shared;

import java.util.List;

public record OrderResponseDTO(
        int orderId,
        OrderStatus orderStatus,
        boolean success,
        String message,
        List<OrderItemDTO> data
) {
}
