package shared;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonCodecTest {
    JsonCodec jsonCodec;
    String testJson;
    OrderItemDTO testOrder;

    @BeforeEach
    void setUp() {
        jsonCodec = new JsonCodec();
    }

    @Test
    void serialize() {
        testOrder = new OrderItemDTO(456,OrderStatus.COMPLETED,3);
        String expectJson = "{\"orderId\":456,\"orderStatus\":\"COMPLETED\",\"quantity\":3}";
        String serialize = jsonCodec.serialize(testOrder);
        assertEquals(expectJson, serialize);
    }

    @Test
    void deserialize() {
        testJson = "{\"orderId\":123,\"orderStatus\":\"READY\",\"quantity\":1}";
        OrderItemDTO deserialize = jsonCodec.deserialize(testJson, OrderItemDTO.class);
        assertEquals(deserialize.orderId(), 123);
        assertEquals(deserialize.orderStatus(), OrderStatus.READY);
        assertEquals(deserialize.quantity(), 1);
    }
}