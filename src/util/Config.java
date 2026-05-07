package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static final Properties properties = new Properties();

    static {
        try (FileInputStream input = new FileInputStream("src/util/.env")) {
            properties.load(input);
        } catch (IOException e) {
            System.err.println("Warning: .env file not found or could not be read.");
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
