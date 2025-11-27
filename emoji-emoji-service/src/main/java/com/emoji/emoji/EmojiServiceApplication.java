package com.emoji.emoji;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.emoji.emoji.mapper")
public class EmojiServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmojiServiceApplication.class, args);
    }
}