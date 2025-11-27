package com.emoji.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableFeignClients(basePackages = "com.emoji.admin.feign")  // 添加这个注解
@RestController
public class AdminServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminServiceApplication.class, args);
    }
    
    @GetMapping("/health")
    public String health() {
        return "Admin Service is running successfully!";
    }
    
    @GetMapping("/")
    public String home() {
        return "Welcome to Emoji Admin Service";
    }
}