package com.example.demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class App {
    private static final Logger LOG = LogManager.getLogger(App.class);

    public static void main(String[] args) {
        AppConfig config = new ConfigLoader().load("name: world\nretries: 3\n");
        LOG.error(new GreetingService().greet(config));
    }
}
