package ru.netology.bff;

import java.math.BigDecimal;
import java.util.List;

public record OrderDto(
        Long id,
        Long userId,
        BigDecimal totalAmount,
        String currency,
        List<String> items
) {
}
