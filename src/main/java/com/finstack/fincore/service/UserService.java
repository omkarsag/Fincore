package com.finstack.fincore.service;

import com.finstack.fincore.model.User;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Component
public class UserService {

    public static User getUser() {
        Random id = new Random();
        String name = UUID.randomUUID().toString();
        return new User(id.nextInt(), name);
    }
}
