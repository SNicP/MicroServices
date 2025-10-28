package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.model.User;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<String, User> userStorage = new HashMap<>();

    public UserService() {
        userStorage.put("1", new User("1", "Иван Иванов", "ул. Ленина, д.1", "+71111111111", "ivan@example.com"));
        userStorage.put("2", new User("2", "Петр Петров", "ул. Карла Маркса, д.1", "+72222222222", "petr@example.com"));
    }

    public User getUserById(String userId) {
        return userStorage.get(userId);
    }
}
