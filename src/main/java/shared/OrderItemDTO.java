package shared;

public record OrderItemDTO(
        int menuId,
        ProductSize productSize,
        int quantity
) {}
