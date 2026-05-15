package com.example.journalApp.service;

import com.example.journalApp.dto.CreateUserRequest;
import com.example.journalApp.entity.User;
import com.example.journalApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(CreateUserRequest request) {
        User user = new User();
        user.setUserName(request.getUserName().trim());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setSentimentAnalysis(request.isSentimentAnalysis());
        user.setCreatedAt(LocalDateTime.now());
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(List.of("USER"));
        }
        return userRepository.save(user);
    }

    public User getUserByUserName(String userName) {
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userName));
    }
}
