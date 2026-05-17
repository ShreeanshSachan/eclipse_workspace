package com.sales.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.sales.proxy.ServiceProxy;

@RestController
public class ApplicationController {

    @Autowired
    private ServiceProxy proxy;

    @GetMapping(value = "/accessApp")
    public String retreiveInfo() {
        try {
            return proxy.getDetails();
        } catch (Exception e) {
            return "Sorry Service is unavailable";
        }
    }
}