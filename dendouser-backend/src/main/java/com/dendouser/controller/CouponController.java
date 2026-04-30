package com.dendouser.controller;

import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.Coupon;
import com.dendouser.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Coupon>>> getAvailable() {
        List<Coupon> coupons = couponService.getAvailable();
        return ResponseEntity.ok(ApiResponse.success(coupons));
    }

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<Coupon>> validate(@RequestBody Map<String, Object> request) {
        String code = (String) request.get("code");
        Double orderAmount = ((Number) request.get("orderAmount")).doubleValue();

        if (code == null || code.isBlank()) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Coupon code is required"));
        }
        if (orderAmount == null) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Order amount is required"));
        }

        Coupon coupon = couponService.validate(code, orderAmount);
        return ResponseEntity.ok(ApiResponse.success("Coupon is valid", coupon));
    }
}
