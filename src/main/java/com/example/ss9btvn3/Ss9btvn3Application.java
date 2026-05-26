package com.example.ss9btvn3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss9btvn3Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss9btvn3Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(InventoryService inventoryService) {
        return args -> inventoryService.updateStock("P01", 30);
    }

}
