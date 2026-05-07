package com.ltc.redislessonproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisLessonProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisLessonProjectApplication.class, args);
    }

}
