package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonDataReader {

    private static JsonNode jsonNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream input =
                    JsonDataReader.class.getClassLoader()
                            .getResourceAsStream("testdata.json");

            jsonNode = mapper.readTree(input);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getValue(String key) {
        return jsonNode.get(key).asText();
    }
}