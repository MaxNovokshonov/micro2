package ru.netology.bff;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class UserProfileController {

    private final RestTemplate http;
    private final String usersBaseUrl;
    private final String ordersBaseUrl;

    public UserProfileController(RestTemplate http,
                                 @Value("${users.base-url}") String usersBaseUrl,
                                 @Value("${orders.base-url}") String ordersBaseUrl) {
        this.http = http;
        this.usersBaseUrl = usersBaseUrl;
        this.ordersBaseUrl = ordersBaseUrl;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserProfileDto> get(@PathVariable Long userId) {
        UserDto user = http.getForObject(
                usersBaseUrl + "/api/users/{id}",
                UserDto.class,
                userId
        );

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        OrderDto[] ordersArr = http.getForObject(
                ordersBaseUrl + "/api/orders/by-user/{user}",
                OrderDto[].class,
                userId
        );
        List<OrderDto> orders = ordersArr == null ? List.of() : Arrays.asList(ordersArr);

        return ResponseEntity.ok(new UserProfileDto(user, orders));
    }
}