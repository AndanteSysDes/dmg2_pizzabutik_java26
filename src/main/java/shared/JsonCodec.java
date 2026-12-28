package shared;

import tools.jackson.databind.ObjectMapper;

public class JsonCodec {

    private final ObjectMapper mapper = new ObjectMapper();

    public String serialize(Object o) {
        return mapper.writeValueAsString(o);
    }

    public <T> T deserialize(String json, Class<T> cl) {
        return mapper.readValue(json, cl);
    }

}
