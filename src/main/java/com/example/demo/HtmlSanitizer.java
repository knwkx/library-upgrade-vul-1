package com.example.demo;

import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;

public class HtmlSanitizer {

    public String sanitize(String html) {
        return Jsoup.clean(html, Whitelist.basic());
    }
}
