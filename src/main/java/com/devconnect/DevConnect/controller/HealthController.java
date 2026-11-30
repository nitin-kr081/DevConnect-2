package com.devconnect.DevConnect.controller;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health(){
        return "DevConnect backend is LIVE and HEALTHY!!!";
    }

    @GetMapping("/api/v1/status")
    public Map<String,Object> status(){
        Map<String,Object> map = new HashMap<>();
        map.put("Service" , "DevConnect");
        map.put("Status" , "Running");
        map.put("Version" , "1.0.0");
        map.put("Timestamp" , LocalTime.now().toString());
        return map;
    }
}
