package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.example.demo", "com.sales"})
@EnableFeignClients(basePackages = "com.sales.proxy")
public class SaleAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(SaleAppApplication.class, args);
    }
}