package com.finstack.fincore.controllers;

import com.finstack.fincore.model.User;
import com.finstack.fincore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;
import java.util.UUID;

@RestController
public class HomeController {

    @Autowired
    private UserService userService;

    @RequestMapping("/home")
    public ResponseEntity<User> showHome() {
        return ResponseEntity.ok(userService.getUser());
    }
}
