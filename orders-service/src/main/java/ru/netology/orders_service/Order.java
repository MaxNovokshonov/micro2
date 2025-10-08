package ru.netology.orders_service;

import java.math.BigDecimal;
import java.util.List;

public record Order(
        Long id,
        Long userId,
        BigDecimal totalAmount,
        String currency,
        List<String> items
) {
}
