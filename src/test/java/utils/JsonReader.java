package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonReader {

    public static JsonNode readJson(String filePath) {

        ObjectMapper mapper = new ObjectMapper();

        try (InputStream input =
                     JsonReader.class.getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new RuntimeException(
                        "JSON file not found: " + filePath
                );
            }

            return mapper.readTree(input);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Cannot read JSON file: " + filePath, e
            );
        }
    }
}
