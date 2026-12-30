package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {

    public static String propertyReader(String filePath, String key)
            throws IOException {

        // Create Properties object to store key-value pairs
        Properties prop = new Properties();

        // Open the properties file using FileInputStream
        try (InputStream input = new FileInputStream(filePath)) {

            // Load the properties file into Properties object
            prop.load(input);

            // Retrieve the value associated with the specified key
            String value = prop.getProperty(key);

            // Check whether the requested key exists
            if (value == null) {
                throw new IllegalArgumentException(
                        "Property key not found: " + key);
            }

            // Return the retrieved property value
            return value;
        }
    }
}