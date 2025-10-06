package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.Map;

public class JsonReader {

    private static Map<String, Map<String, String>> elements;
    private static Map<String, String> values;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();

            // JSON dosyalarını resources klasöründen okur
            InputStream elementStream = JsonReader.class.getClassLoader()
                    .getResourceAsStream("element-infos/elements.json");
            InputStream valueStream = JsonReader.class.getClassLoader()
                    .getResourceAsStream("value-infos/values.json");

            // JSON -> Map olarak deserialize et
            elements = mapper.readValue(elementStream, Map.class);
            values = mapper.readValue(valueStream, Map.class);

        } catch (Exception e) {
            throw new RuntimeException("JSON dosyaları okunamadı: " + e.getMessage(), e);
        }
    }

    // 🔹 Locator bilgisi çağırmak için
    public static String getLocator(String key) {
        if (elements.containsKey(key)) {
            return elements.get(key).get("value");
        } else {
            throw new RuntimeException("Locator bulunamadı: " + key);
        }
    }

    // 🔹 Locator tipini almak istersen (örneğin id, xpath, cssSelector)
    public static String getLocatorType(String key) {
        if (elements.containsKey(key)) {
            return elements.get(key).get("type");
        } else {
            throw new RuntimeException("Locator tipi bulunamadı: " + key);
        }
    }

    // 🔹 Test verisini almak için
    public static String getValue(String key) {
        if (values.containsKey(key)) {
            return values.get(key);
        } else {
            throw new RuntimeException("Value bulunamadı: " + key);
        }
    }
}
