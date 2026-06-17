package com.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * What it does: Reads config.properties once and keeps it in memory. Any class in the framework can call ConfigReader.getInstance().getBaseUrl() and get the value. It is never loaded more than once.
 * Java principle: Singleton Pattern + Encapsulation
 *
 * Singleton class that reads config.properties exactly once.
 *
 * Singleton means: only one instance of this class ever exists.
 * The constructor is private so nobody can do "new ConfigReader()".
 * The only way to get it is via ConfigReader.getInstance().
 */
public class ConfigReader {

    // The single instance — volatile ensures it is visible to all threads
    private static volatile ConfigReader instance;

    // Stores all the key=value pairs from config.properties
    private final Properties properties;

    // Private constructor — cannot be called from outside this class
    private ConfigReader() {
        properties = new Properties();
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException(
                    "config.properties not found. Make sure it is in src/main/resources/");
            }
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    /**
     * Returns the one and only instance of ConfigReader.
     * Thread-safe using double-checked locking.
     */
    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    /**
     * Reads a property by key.
     * System properties (set via -Dkey=value on the command line) override the file value.
     * This lets you run: mvn test -Dheadless=true without editing any file.
     */
    public String get(String key) {
        String value = System.getProperty(key, properties.getProperty(key));
        if (value == null || value.isEmpty()) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }

    // Convenience methods so callers do not have to know the exact property key names
    public String  getBaseUrl()         { return get("base.url"); }
    public String  getBrowser()         { return get("browser"); }
    public boolean isHeadless()         { return Boolean.parseBoolean(get("headless")); }
    public int     getImplicitWait()    { return Integer.parseInt(get("implicit.wait")); }
    public int     getExplicitWait()    { return Integer.parseInt(get("explicit.wait")); }
    public int     getPageLoadTimeout() { return Integer.parseInt(get("page.load.timeout")); }

    // Full URL helpers (base URL + path)
    public String getLoginUrl()         { return getBaseUrl() + get("login.url"); }
    public String getCheckboxesUrl()    { return getBaseUrl() + get("checkboxes.url"); }
    public String getDropdownUrl()      { return getBaseUrl() + get("dropdown.url"); }
    public String getSecureUrl()        { return getBaseUrl() + get("secure.url"); }
}