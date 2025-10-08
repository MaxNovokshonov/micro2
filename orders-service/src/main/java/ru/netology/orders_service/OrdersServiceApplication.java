package ru.netology.orders_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class OrdersServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(OrdersServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner init(OrderRepository repo) {
		return args -> {
			repo.save(new Order(
					1001L,
					1L,
					new BigDecimal("59.97"),
					"EUR",
					List.of("Кофе арабика", "Термокружка x2")
			));
			repo.save(new Order(
					1002L,
					1L,
					new BigDecimal("15.00"),
					"EUR",
					List.of("Фильтры для кофе x3")
			));
		};
	}
}
