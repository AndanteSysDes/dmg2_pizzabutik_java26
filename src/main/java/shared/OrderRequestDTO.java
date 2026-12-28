package shared;

import java.util.List;

public record OrderRequestDTO(
        List<OrderItemDTO> data
) {
    public Protocol protocol() {
        return Protocol.CREATE_ORDER;
    }
}
