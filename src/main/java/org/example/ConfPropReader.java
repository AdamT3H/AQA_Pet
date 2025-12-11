package org.example;

import java.io.IOException;
import java.util.Properties;

public class ConfPropReader {
    static Properties properties = new Properties();

    static {
        try {
            properties.load(
                    ConfPropReader.class
                            .getClassLoader()
                            .getResourceAsStream("confProp")
            );
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config", e);
        }
    }

    public static String getConfProp(String key) {
        return properties.getProperty(key);
    }

    public static void main(String[] args) {
       getConfProp("trello_KEY");
    }
}
