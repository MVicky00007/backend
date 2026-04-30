package com.dendouser.service;

import com.dendouser.dto.request.UpdateProfileRequest;
import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.User;
import com.dendouser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public User getProfile(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
    }

    public User updateProfile(String userId, UpdateProfileRequest request) {
        User user = getProfile(userId);

        if (request.getName() != null) user.setName(request.getName());
        if (request.getEmail() != null) user.setEmail(request.getEmail());
        if (request.getGender() != null) user.setGender(request.getGender());
        if (request.getAvatarUrl() != null) user.setAvatarUrl(request.getAvatarUrl());
        if (request.getDob() != null) user.setDob(request.getDob());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User updateLanguage(String userId, String language) {
        User user = getProfile(userId);
        user.setLanguage(language);
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public User updateSubscription(String userId, boolean isSubscribed, String subscriptionPlan) {
        User user = getProfile(userId);
        user.setSubscribed(isSubscribed);
        user.setSubscriptionPlan(subscriptionPlan);
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }
}
