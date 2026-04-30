package com.dendouser.service;

import com.dendouser.exception.BadRequestException;
import com.dendouser.model.OtpRecord;
import com.dendouser.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class OtpService {

    private final OtpRepository otpRepository;
    private static final int OTP_EXPIRY_MINUTES = 5;

    public String generateOtp(String phone) {
        // Delete any existing OTPs for this phone
        otpRepository.deleteByPhone(phone);

        // Generate 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(999999));

        OtpRecord otpRecord = OtpRecord.builder()
                .phone(phone)
                .otp(otp)
                .expiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES))
                .verified(false)
                .build();

        otpRepository.save(otpRecord);

        // In production, integrate with SMS provider (Twilio, AWS SNS, etc.)
        // For development, we log the OTP
        log.info("OTP for phone {}: {}", phone, otp);

        return otp;
    }

    public boolean verifyOtp(String phone, String otp) {
        OtpRecord otpRecord = otpRepository.findByPhoneAndVerifiedFalse(phone)
                .orElseThrow(() -> new BadRequestException("No pending OTP found for this phone number. Please request a new OTP."));

        if (LocalDateTime.now().isAfter(otpRecord.getExpiresAt())) {
            otpRepository.delete(otpRecord);
            throw new BadRequestException("OTP has expired. Please request a new one.");
        }

        if (!otpRecord.getOtp().equals(otp)) {
            throw new BadRequestException("Invalid OTP. Please check and try again.");
        }

        // Mark OTP as verified
        otpRecord.setVerified(true);
        otpRepository.save(otpRecord);

        return true;
    }
}
