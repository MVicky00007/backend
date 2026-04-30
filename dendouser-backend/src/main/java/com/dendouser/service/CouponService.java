package com.dendouser.service;

import com.dendouser.exception.BadRequestException;
import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.Coupon;
import com.dendouser.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    public List<Coupon> getAvailable() {
        return couponRepository.findByIsActiveTrue().stream()
                .filter(c -> c.getExpiresAt() == null || c.getExpiresAt().isAfter(LocalDateTime.now()))
                .toList();
    }

    public Coupon validate(String code, Double orderAmount) {
        Coupon coupon = couponRepository.findByCodeAndIsActiveTrue(code)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon", "code", code));

        if (coupon.getExpiresAt() != null && coupon.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("This coupon has expired.");
        }

        if (coupon.getMinOrderAmount() != null && orderAmount < coupon.getMinOrderAmount()) {
            throw new BadRequestException(
                    String.format("Minimum order amount of ₹%.0f required for this coupon.", coupon.getMinOrderAmount())
            );
        }

        return coupon;
    }
}
