package com.juggle.im.example;

import com.juggle.im.JuggleIm;

import java.util.Map;

/**
 * Loads example credentials from the environment without committing app secrets.
 */
public final class ExampleConfig {
    private static final String DEFAULT_API_URL = "http://127.0.0.1:9001";

    private ExampleConfig() {
    }

    public static JuggleIm fromEnvironment() {
        return fromEnvironment(System.getenv());
    }

    static JuggleIm fromEnvironment(Map<String, String> environment) {
        String appKey = required(environment, "JUGGLEIM_APP_KEY");
        String appSecret = required(environment, "JUGGLEIM_APP_SECRET");
        String apiUrl = environment.get("JUGGLEIM_API_URL");
        if (apiUrl == null || apiUrl.isBlank()) {
            apiUrl = DEFAULT_API_URL;
        }
        return new JuggleIm(appKey, appSecret, apiUrl);
    }

    private static String required(Map<String, String> environment, String name) {
        String value = environment.get(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required environment variable: " + name);
        }
        return value;
    }
}
