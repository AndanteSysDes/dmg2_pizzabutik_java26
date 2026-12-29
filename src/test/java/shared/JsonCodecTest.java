package shared;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JsonCodecTest {
    JsonCodec jsonCodec;
    String testJson;
    OrderItemDTO testOrder;
    MenuResponseDTO testMenu;

    @BeforeEach
    void setUp() {
        jsonCodec = new JsonCodec();
    }

    @Test
    void serializeFromOrderItemDTO() {
        testOrder = new OrderItemDTO(456,OrderStatus.COMPLETED,3);
        String expectJson = "{\"orderId\":456,\"orderStatus\":\"COMPLETED\",\"quantity\":3}";
        String serialize = jsonCodec.serialize(testOrder);
        assertEquals(expectJson, serialize);
    }

    @Test
    void serializeFromMenuResponseDTO() {
        HashMap<ProductSize, Double> priceMap = new HashMap<ProductSize, Double>();
        priceMap.put(ProductSize.S, 100.0);
        priceMap.put(ProductSize.M, 130.0);
        priceMap.put(ProductSize.L, 130.0);

        List<String> ingredients = new ArrayList<String>();
        ingredients.add("Banana");
        ingredients.add("Chicken");

        testMenu = new MenuResponseDTO(9999,"OstPizza", priceMap, ingredients);
        String serialize = jsonCodec.serialize(testMenu);

        String expectation = "{\"menuId\":9999,\"productName\":\"OstPizza\",\"priceMap\":{\"S\":100.0,\"M\":130.0,\"L\":130.0},\"ingredients\":[\"Banana\",\"Chicken\"]}";
        assertEquals(expectation, serialize);
    }

    @Test
    void deserializeToOrderItemDTO() {
        testJson = "{\"orderId\":123,\"orderStatus\":\"READY\",\"quantity\":1}";
        OrderItemDTO deserialize = jsonCodec.deserialize(testJson, OrderItemDTO.class);
        assertEquals(deserialize.orderId(), 123);
        assertEquals(deserialize.orderStatus(), OrderStatus.READY);
        assertEquals(deserialize.quantity(), 1);
    }


    @Test
    void deserializeToMenuResponseDTO() {
        testJson = "{\"menuId\":9999,\"productName\":\"OstPizza\",\"priceMap\":{\"S\":100.0,\"M\":130.0,\"L\":130.0},\"ingredients\":[\"Banana\",\"Chicken\"]}";

        MenuResponseDTO deserialize = jsonCodec.deserialize(testJson, MenuResponseDTO.class);
        assertEquals(deserialize.menuId(), 9999);
        assertEquals(deserialize.productName(), "OstPizza");
        assertEquals(deserialize.priceMap().get(ProductSize.S), 100.0);
        assertEquals(deserialize.ingredients().size(), 2);
    }
}