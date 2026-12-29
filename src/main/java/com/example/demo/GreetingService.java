package com.example.demo;

import java.util.Map;
import org.apache.commons.text.StringSubstitutor;

public class GreetingService {

    public String greet(AppConfig config) {
        StringSubstitutor substitutor = new StringSubstitutor(Map.of("name", config.getName()));
        return substitutor.replace("Hello, ${name}!");
    }
}
