package business;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

public class JsonSerializerBusiness {

    private static final ObjectMapper mapper;

    static {
        mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.configure(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES, false);
    }

    private JsonSerializerBusiness() {}

    public static String serialize(AbstractBusiness abstractBusiness) {
        if (abstractBusiness == null) {
            return null;
        }

        try {
            return mapper.writeValueAsString(abstractBusiness);
        } catch (JsonProcessingException e) {
            System.err.println("Error serializing object to JSON: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public static AbstractBusiness deserialize(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }

        try {
            return mapper.readValue(json, AbstractBusiness.class);
        } catch (JsonProcessingException e) {
            System.err.println("Error deserializing JSON to AbstractBusiness: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public static String prettyPrint(String json) {
        if (json == null || json.trim().isEmpty()) {
            return json;
        }

        try {
            Object jsonObject = mapper.readValue(json, Object.class);
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
        } catch (JsonProcessingException e) {
            System.err.println("Error formatting JSON: " + e.getMessage());
            return json;
        }
    }

    public static boolean isValidJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return false;
        }

        try {
            mapper.readTree(json);
            return true;
        } catch (JsonProcessingException e) {
            return false;
        }
    }
}
