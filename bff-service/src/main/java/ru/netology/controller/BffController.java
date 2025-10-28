package ru.netology.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.model.UserOrders;
import ru.netology.service.BffService;

@RestController
public class BffController {

    private final BffService bffService;

    public BffController(BffService bffService) {
        this.bffService = bffService;
    }

    @GetMapping("/api/bff/user/{userId}")
    public ResponseEntity<UserOrders> getUserOrders(@PathVariable String userId) {
        UserOrders userOrders = bffService.getUserOrders(userId);
        if (userOrders == null || userOrders.getUser() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOrders);
    }
}
