package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

/**
 * Loads test data from testdata.json so credentials and expected
 * values are never hardcoded inside @Test methods. This is the
 * core of "data-driven" testing - same test logic, different data.
 */
public class TestDataReader {

    private static final String DATA_PATH = "src/main/resources/testdata.json";
    private static JsonNode rootNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(new File(DATA_PATH));
        } catch (IOException e) {
            throw new RuntimeException("Could not load testdata.json: " + e.getMessage());
        }
    }

    public static JsonNode get(String key) {
        return rootNode.get(key);
    }

    public static String getField(String section, String field) {
        return rootNode.get(section).get(field).asText();
    }
}
