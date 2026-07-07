// FILE: src/main/java/com/clinic/queue/service/UserService.java
package com.clinic.queue.service;
import org.springframework.transaction.annotation.Transactional;

import com.clinic.queue.entity.User;
import com.clinic.queue.exception.ResourceNotFoundException;
import com.clinic.queue.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    public boolean emailTaken(String email) {
        return userRepository.existsByEmail(email);
    }

    public List<User> listAll() {
        return userRepository.findAll();
    }
    @Transactional
    public User setEnabled(Long userId, boolean enabled) {
        User user = getById(userId);
        user.setEnabled(enabled);
        return userRepository.save(user);
    }
}