package org.example.watergatedemo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.watergatedemo.mapper")
public class WatergateDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(WatergateDemoApplication.class, args);
    }
}