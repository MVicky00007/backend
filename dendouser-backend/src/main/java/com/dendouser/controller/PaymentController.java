package com.dendouser.controller;

import com.dendouser.dto.request.ProcessPaymentRequest;
import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.Payment;
import com.dendouser.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    private String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping("/process")
    public ResponseEntity<ApiResponse<Payment>> processPayment(
            @Valid @RequestBody ProcessPaymentRequest request) {
        String userId = getCurrentUserId();
        Payment payment = paymentService.processPayment(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Payment processed successfully", payment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Payment>> getStatus(@PathVariable String id) {
        String userId = getCurrentUserId();
        Payment payment = paymentService.getStatus(id, userId);
        return ResponseEntity.ok(ApiResponse.success(payment));
    }
}
