package com.finstack.fincore.controllers;

import com.finstack.fincore.entities.User;
import com.finstack.fincore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    //Get List of users
    @GetMapping("/list")
    public ResponseEntity<List<User>> getUserList() {
        List<User> users = userService.getUserList();
        return ResponseEntity.ok(users);
    }


    //Get User by ID with Path Variable
    @GetMapping("/{id}")
    public ResponseEntity<Optional<User>> getUser(@PathVariable Long id) {
        Optional<User> user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    //Get User By ID with RequestParam
    @GetMapping(params = "id")
    public ResponseEntity<Optional<User>> getUserById(@RequestParam Long id) {
        Optional<User> user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    //Get user by name
    @GetMapping(params = "name")
    public ResponseEntity<List<User>> getUserByName(@RequestParam String name) {
        List<User> users = userService.getUsersByName(name);
        return ResponseEntity.ok(users);
    }

    //Search Users
    @GetMapping(params = "search")
    public ResponseEntity<List<User>> getUsersBySearch(@RequestParam String search) {
        List<User> users = userService.searchUsers(search);

        return ResponseEntity.ok(users);
    }

    //Creaete User
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody(required = false) User user) {
        User savedUser = userService.createUser(user);

        return ResponseEntity.ok(savedUser);
    }

    //Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteUser(@PathVariable Long id) {
        Boolean isDeleted = userService.deleteUserById(id);
        return ResponseEntity.ok(isDeleted);
    }

    //Update User
    @PutMapping("{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody(required = false) User user) {
        User responseUser = userService.updateUser(id, user);
        return ResponseEntity.ok(responseUser);
    }
}
