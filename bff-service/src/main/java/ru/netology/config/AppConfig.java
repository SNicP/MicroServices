package ru.netology.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${service.urls.users}")
    private String usersServiceUrl;

    @Value("${service.urls.orders}")
    private String ordersServiceUrl;

    public String getUsersServiceUrl() {
        return usersServiceUrl;
    }

    public String getOrdersServiceUrl() {
        return ordersServiceUrl;
    }
}
