package shared;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class JsonCodec {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static String serialize(Object object) {
        return mapper.writeValueAsString(object);
    }

    public static <T> T deserialize(String json, Class<T> cl) {
        return mapper.readValue(json, cl);
    }

    // TODO Doc add
    public static <T> T deserialize(String json, TypeReference<T> type) {
        return mapper.readValue(json, type);
    }

    // TODO Doc add
    public static JsonNode readTree(String json) {
        return mapper.readTree(json);
    }

    // TODO Doc add
    public static <T> T deserialize(JsonNode node, Class<T> cl) {
        return mapper.treeToValue(node, cl);
    }



}
