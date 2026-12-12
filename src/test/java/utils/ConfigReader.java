package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getResourceAsStream("/config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found in src/test/resources");
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
        }
    }

    private ConfigReader() {
    }

    /** Command line value (-Dkey=value) wins over config.properties */
    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key).trim());
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key).trim());
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ConfigReader.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/ConfigReader.java
 * KYA KARTI HAI  : config.properties file ko padhti hai (URL, browser, timeout)
 * NOTE           : Isme koi change nahi karna.
 */
