package com.example.demo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AppTest {

    @Test
    public void loadsConfig() {
        AppConfig config = new ConfigLoader().load("name: demo\nretries: 3\n");
        assertEquals("demo", config.getName());
        assertEquals(3, config.getRetries());
    }

    @Test
    public void dumpCanBeLoadedAgain() {
        ConfigLoader loader = new ConfigLoader();
        AppConfig config = loader.load("name: demo\nretries: 5\n");
        assertEquals(5, loader.load(loader.dump(config)).getRetries());
    }

    @Test
    public void greets() {
        AppConfig config = new ConfigLoader().load("name: Ada\nretries: 1\n");
        assertEquals("Hello, Ada!", new GreetingService().greet(config));
    }

    @Test
    public void stripsScripts() {
        String clean = new HtmlSanitizer().sanitize("<p>hi</p><script>alert(1)</script>");
        assertEquals("<p>hi</p>", clean.trim());
    }

    @Test
    public void exportsJson() throws java.io.IOException {
        AppConfig config = new ConfigLoader().load("name: demo\nretries: 3\n");
        String json = new JsonExporter().toJson(config);
        assertTrue(json.contains("\"name\" : \"demo\""));
        assertTrue(json.contains("\"retries\" : 3"));
    }
}
