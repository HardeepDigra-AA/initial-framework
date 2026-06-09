package com.saucedemo.config;

import com.saucedemo.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;

    static {
        try (FileInputStream fileInputStream = new FileInputStream(FrameworkConstants.CONFIG_FILE_PATH)) {
            properties = new Properties();
            properties.load(fileInputStream);
            logger.info("Configuration properties loaded successfully.");
        } catch (IOException e) {
            logger.error("Failed to load configuration properties from path: " + FrameworkConstants.CONFIG_FILE_PATH, e);
            throw new RuntimeException("Configuration properties file not found or failed to load.", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property key '" + key + "' not found in config.properties!");
            return null;
        }
        return value.trim();
    }

    public static int getIntProperty(String key) {
        String value = getProperty(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.error("Failed to parse key '" + key + "' value '" + value + "' to integer. Using default 10.", e);
            return 10;
        }
    }
}
