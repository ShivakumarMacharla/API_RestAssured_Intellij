package uitls;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtils {

    static Properties properties = new Properties();
    static FileInputStream file;
    public  static Properties loadDataFromJSONProperties() throws IOException {
        try {
            file = new FileInputStream("src/test/resources/properties/json.properties");
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return properties;
    }
}
