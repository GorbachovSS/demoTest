package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class getController {

    private static final String[] MESSAGES = {
            "Сообщение 1: Привет!",
            "Сообщение 2: Как дела?",
            "Сообщение 3: Сегодня хорошая погода.",
            "Сообщение 4: Spring Boot работает!",
            "Сообщение 5: Это заглушка.",
            "Сообщение 6: Удачного дня!"
    };

    private final Random random = new Random();

    @GetMapping("/stub")
    public String getRandomMessage() {
        int index = random.nextInt(MESSAGES.length);
        return MESSAGES[index];
    }
}