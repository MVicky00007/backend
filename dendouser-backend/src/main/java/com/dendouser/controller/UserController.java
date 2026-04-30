package com.dendouser.controller;

import com.dendouser.dto.request.UpdateProfileRequest;
import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.User;
import com.dendouser.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<User>> getProfile() {
        String userId = getCurrentUserId();
        User user = userService.getProfile(userId);
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<User>> updateProfile(@RequestBody UpdateProfileRequest request) {
        String userId = getCurrentUserId();
        User user = userService.updateProfile(userId, request);
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", user));
    }

    @PutMapping("/language")
    public ResponseEntity<ApiResponse<User>> updateLanguage(@RequestBody Map<String, String> request) {
        String userId = getCurrentUserId();
        String language = request.get("language");
        if (language == null || language.isBlank()) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Language is required"));
        }
        User user = userService.updateLanguage(userId, language);
        return ResponseEntity.ok(ApiResponse.success("Language updated successfully", user));
    }

    @PutMapping("/subscription")
    public ResponseEntity<ApiResponse<User>> updateSubscription(@RequestBody Map<String, Object> request) {
        String userId = getCurrentUserId();
        boolean isSubscribed = Boolean.parseBoolean(String.valueOf(request.get("isSubscribed")));
        String subscriptionPlan = (String) request.get("subscriptionPlan");
        User user = userService.updateSubscription(userId, isSubscribed, subscriptionPlan);
        return ResponseEntity.ok(ApiResponse.success("Subscription updated successfully", user));
    }
}
