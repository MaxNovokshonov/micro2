package ru.netology.bff;

import java.util.List;

public record UserProfileDto(
        UserDto user,
        List<OrderDto> orders
) {
}