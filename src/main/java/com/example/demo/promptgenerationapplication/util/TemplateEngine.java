package com.example.demo.promptgenerationapplication.util;

import java.util.Map;

public class TemplateEngine {

    private TemplateEngine() {
        // Prevent instantiation
    }

    public static String process(String template, Map<String, String> values) {

        for (Map.Entry<String, String> entry : values.entrySet()) {

            String placeholder = "{{" + entry.getKey() + "}}";

            template = template.replace(
                    placeholder,
                    entry.getValue() == null ? "" : entry.getValue()
            );
        }

        return template;
    }
}