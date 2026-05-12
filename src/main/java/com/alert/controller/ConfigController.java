package com.alert.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/config")
@RefreshScope
public class ConfigController {

    @Value("${spring.datasource.url:jdbc:mysql://localhost:3306/alertdb}")
    private String dbUrl;

    @Value("${message.greeting:Hello}")
    private String greeting;

    @Value("${alert.max-retry-count:5}")
    private int retryCount;

    @GetMapping
    public Map<String, Object> getConfig() {

        Map<String, Object> map = new HashMap<>();

        map.put("dbUrl", dbUrl);
        map.put("greeting", greeting);
        map.put("retryCount", retryCount);

        return map;
    }
}
