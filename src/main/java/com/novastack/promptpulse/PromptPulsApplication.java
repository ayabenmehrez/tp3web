package com.novastack.promptpulse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.novastack.promptpulse.repository")
public class PromptPulsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PromptPulsApplication.class, args);
    }
}