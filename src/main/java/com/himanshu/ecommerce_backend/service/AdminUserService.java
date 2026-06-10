package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.entity.User;
import com.himanshu.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository;

    public String toggleUserBan(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // Flip the switch: If true, make false. If false, make true.
        user.setActive(!user.isActive());
        userRepository.save(user);

        return user.isActive() ? "User account activated successfully." : "User account banned successfully.";
    }
}