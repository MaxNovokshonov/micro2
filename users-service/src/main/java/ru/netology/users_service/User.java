package ru.netology.users_service;

public record User(
        Long id,
        String fullName,
        String shippingAddress,
        String phone,
        String email
) {}