package ru.netology.bff;

public record UserDto(
        Long id,
        String fullName,
        String shippingAddress,
        String phone,
        String email
) {
}