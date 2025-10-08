package ru.netology.orders_service;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {
    private final Map<Long, Order> storage = new ConcurrentHashMap<>();

    public List<Order> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(o -> Objects.equals(o.userId(), userId))
                .collect(Collectors.toList());
    }

    public void save(Order order) {
        storage.put(order.id(), order);
    }
}
