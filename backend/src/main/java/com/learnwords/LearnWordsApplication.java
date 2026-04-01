package com.learnwords;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class LearnWordsApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearnWordsApplication.class, args);
    }
}
