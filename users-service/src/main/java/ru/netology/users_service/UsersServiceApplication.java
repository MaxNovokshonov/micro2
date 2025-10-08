package ru.netology.users_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UsersServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UsersServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            repo.save(new User(1L, "Иванов Иван Иванович",
                    "Москва, ул. Пушкина, д. 1",
                    "+7-900-000-00-01",
                    "ivanov@example.com"));
            repo.save(new User(2L, "Петров Пётр Петрович",
                    "Санкт-Петербург, Невский пр., д. 10",
                    "+7-900-000-00-02",
                    "petrov@example.com"));
        };
    }
}
