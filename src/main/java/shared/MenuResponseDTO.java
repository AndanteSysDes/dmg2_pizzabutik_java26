package shared;

import java.util.List;
import java.util.Map;

public record MenuResponseDTO(
        int menuId,
        String productName,
        Map<ProductSize, Double> priceMap,
        List<String> ingredients
) {}
