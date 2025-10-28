package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.model.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final List<Order> orderStorage = new ArrayList<>();

    public OrderService() {
        orderStorage.add(new Order("1", "1", 100.0, "RUB", List.of("item1", "item2")));
        orderStorage.add(new Order("2", "1", 150.0, "RUB", List.of("item3")));
        orderStorage.add(new Order("3", "2", 50.0, "USD", List.of("item4", "item5")));
    }

    public List<Order> getOrdersByUserId(String userId) {
        return orderStorage.stream()
                .filter(order -> order.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
}
