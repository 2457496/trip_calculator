package com.cts.tripcalc.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Utility class to read configuration properties
 * Provides centralized configuration management for the framework
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ConfigReader {
    
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";
    
    /**
     * Constructor - Loads properties file on instantiation
     */
    public ConfigReader() {
        properties = new Properties();
        loadProperties();
    }
    
    /**
     * Load properties from config file
     */
    private void loadProperties() {
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(fis);
            logger.info("Configuration properties loaded successfully from: {}", CONFIG_FILE_PATH);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", CONFIG_FILE_PATH, e);
            throw new RuntimeException("Configuration file not found at: " + CONFIG_FILE_PATH, e);
        }
    }
    
    /**
     * Get property value by key
     * 
     * @param key Property key
     * @return Property value
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property '{}' not found in configuration file", key);
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }
    
    /**
     * Get property value by key with default value
     * 
     * @param key Property key
     * @param defaultValue Default value if key not found
     * @return Property value or default value
     */
    public String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.info("Property '{}' not found. Using default value: {}", key, defaultValue);
            return defaultValue;
        }
        return value.trim();
    }
    
    /**
     * Get integer property value
     * 
     * @param key Property key
     * @return Integer value
     */
    public int getIntProperty(String key) {
        String value = getProperty(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.error("Property '{}' value '{}' is not a valid integer", key, value);
            throw new RuntimeException("Property '" + key + "' is not a valid integer: " + value, e);
        }
    }
    
    /**
     * Get boolean property value
     * 
     * @param key Property key
     * @return Boolean value
     */
    public boolean getBooleanProperty(String key) {
        String value = getProperty(key);
        return Boolean.parseBoolean(value);
    }
    
    /**
     * Check if property exists
     * 
     * @param key Property key
     * @return true if property exists, false otherwise
     */
    public boolean hasProperty(String key) {
        return properties.containsKey(key);
    }
}
