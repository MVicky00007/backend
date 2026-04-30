package com.dendouser.service;

import com.dendouser.dto.response.AuthResponse;
import com.dendouser.model.User;
import com.dendouser.repository.UserRepository;
import com.dendouser.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final OtpService otpService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public void sendOtp(String phone) {
        String otp = otpService.generateOtp(phone);
        log.info("OTP sent to {}: {} (development mode)", phone, otp);
        // In production: integrate SMS gateway here
    }

    public AuthResponse verifyOtpAndLogin(String phone, String otp) {
        // Verify OTP
        otpService.verifyOtp(phone, otp);

        // Check if user exists, create if not
        boolean isNewUser = !userRepository.existsByPhone(phone);
        User user;

        if (isNewUser) {
            user = User.builder()
                    .phone(phone)
                    .language("en")
                    .isSubscribed(false)
                    .build();
            user = userRepository.save(user);
            log.info("New user created with phone: {}", phone);
        } else {
            user = userRepository.findByPhone(phone)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            log.info("Existing user logged in: {}", user.getId());
        }

        // Generate JWT
        String token = jwtUtil.generateToken(user.getId(), user.getPhone());

        return AuthResponse.builder()
                .token(token)
                .user(user)
                .isNewUser(isNewUser)
                .build();
    }
}
