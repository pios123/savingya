package com.savingya2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.savingya2.mapper")
@SpringBootApplication
public class Savingya2Application {

    public static void main(String[] args) {
        SpringApplication.run(Savingya2Application.class, args);
    }

}
