package shared;

import java.util.HashMap;
import java.util.List;

public record MenuResponseDTO(
        int menuId,
        String productName,
        HashMap<ProductSize, Double> priceMap,
        List<String> ingredients
) {}
