package com.mytoon.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MyToonApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyToonApplication.class, args);
    }

}
