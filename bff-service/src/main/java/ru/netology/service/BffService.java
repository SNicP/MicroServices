package ru.netology.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.netology.config.AppConfig;
import ru.netology.model.Order;
import ru.netology.model.User;
import ru.netology.model.UserOrders;

import java.util.Arrays;
import java.util.List;

@Service
public class BffService {

    private final RestTemplate restTemplate;
    private final AppConfig appConfig;

    public BffService(RestTemplate restTemplate, AppConfig appConfig) {
        this.restTemplate = restTemplate;
        this.appConfig = appConfig;
    }

    public UserOrders getUserOrders(String userId) {
        User user = restTemplate.getForObject(appConfig.getUsersServiceUrl() + "/" + userId, User.class);
        if (user == null) {
            return null;
        }
        Order[] ordersArray = restTemplate.getForObject(appConfig.getOrdersServiceUrl() + "/by-user/" + userId, Order[].class);
        List<Order> orders = ordersArray != null ? Arrays.asList(ordersArray) : List.of();

        return new UserOrders(user, orders);
    }
}
