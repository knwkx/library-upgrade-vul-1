package com.example.demo;

import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;

public class HtmlSanitizer {

    public String sanitize(String html) {
        return Jsoup.clean(html, Safelist.basic());
    }
}
