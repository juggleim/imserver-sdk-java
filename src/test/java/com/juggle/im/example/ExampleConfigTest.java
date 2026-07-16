package com.juggle.im.example;

import com.juggle.im.JuggleIm;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ExampleConfigTest {
    @Test
    public void loadsCredentialsAndApiUrl() {
        Map<String, String> environment = new HashMap<>();
        environment.put("JUGGLEIM_APP_KEY", "app-key");
        environment.put("JUGGLEIM_APP_SECRET", "app-secret");
        environment.put("JUGGLEIM_API_URL", "https://example.test");

        JuggleIm sdk = ExampleConfig.fromEnvironment(environment);

        assertEquals("app-key", sdk.getAppkey());
        assertEquals("app-secret", sdk.getSecret());
        assertEquals("https://example.test", sdk.getApiUrl());
    }

    @Test
    public void usesCurrentLocalServerApiPortByDefault() {
        Map<String, String> environment = new HashMap<>();
        environment.put("JUGGLEIM_APP_KEY", "app-key");
        environment.put("JUGGLEIM_APP_SECRET", "app-secret");

        JuggleIm sdk = ExampleConfig.fromEnvironment(environment);

        assertEquals("http://127.0.0.1:9001", sdk.getApiUrl());
    }

    @Test(expected = IllegalStateException.class)
    public void rejectsMissingSecret() {
        Map<String, String> environment = new HashMap<>();
        environment.put("JUGGLEIM_APP_KEY", "app-key");

        ExampleConfig.fromEnvironment(environment);
    }
}
