package com.finstack.fincore.service;

import com.finstack.fincore.entities.User;
import com.finstack.fincore.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserService {
    private final UserRepository userRepository;

    // Constructor Injection (BEST PRACTICE)
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUserList() {
        return userRepository.findAll();
    }

    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public List<User> searchUsers(String searchTxt) {
        return userRepository.findByFirstNameOrLastName(searchTxt);
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByFirstNameContainingIgnoreCase(name);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Boolean deleteUserById(Long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public User updateUser(Long id, User user) {
        return userRepository.findById(id).map(existingUser -> {

            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setEmail(user.getEmail());
            existingUser.setPassword(user.getPassword());
            return userRepository.save(existingUser);
        }).orElse(null);

    }
}
