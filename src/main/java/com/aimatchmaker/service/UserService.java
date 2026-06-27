package com.aimatchmaker.service;

import com.aimatchmaker.model.User;
import com.aimatchmaker.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String phone, String rawPassword) {
        User user = new User();
        user.setPhoneNumber(phone);
        user.setPasswordHash(rawPassword);
        return userRepository.save(user);
    }

    public boolean login(String phone, String password) {
        Optional<User> userOpt = userRepository.findByPhoneNumber(phone);
        return userOpt.filter(u -> u.getPasswordHash().equals(password)).isPresent();
    }

    public void activateVip(String userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setVip(true);
        userRepository.save(user);
    }
}