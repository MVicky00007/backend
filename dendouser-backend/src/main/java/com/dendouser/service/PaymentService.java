package com.dendouser.service;

import com.dendouser.dto.request.ProcessPaymentRequest;
import com.dendouser.exception.BadRequestException;
import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.Order;
import com.dendouser.model.Payment;
import com.dendouser.repository.OrderRepository;
import com.dendouser.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment processPayment(String userId, ProcessPaymentRequest request) {
        // Validate order exists
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", request.getOrderId()));

        if (!order.getUserId().equals(userId)) {
            throw new BadRequestException("You are not authorized to pay for this order.");
        }

        // Check if payment already exists for this order
        paymentRepository.findByOrderId(request.getOrderId()).ifPresent(existingPayment -> {
            if (existingPayment.getStatus() == Payment.PaymentStatus.SUCCESS) {
                throw new BadRequestException("Payment already processed for this order.");
            }
        });

        Payment.PaymentMethod method;
        try {
            method = Payment.PaymentMethod.valueOf(request.getMethod().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid payment method: " + request.getMethod());
        }

        // Mock payment processing - in production integrate with Razorpay, Stripe, etc.
        String transactionId = "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();

        // Simulate payment success (mock)
        Payment.PaymentStatus status = method == Payment.PaymentMethod.COD
                ? Payment.PaymentStatus.PENDING
                : Payment.PaymentStatus.SUCCESS;

        Payment payment = Payment.builder()
                .userId(userId)
                .orderId(request.getOrderId())
                .amount(request.getAmount())
                .method(method)
                .status(status)
                .transactionId(transactionId)
                .gateway("MOCK_GATEWAY")
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        // Update order with payment ID and move to PREPARING if payment succeeded
        order.setPaymentId(savedPayment.getId());
        if (status == Payment.PaymentStatus.SUCCESS) {
            order.setStatus(Order.OrderStatus.PREPARING);
        }
        orderRepository.save(order);

        log.info("Payment processed: {} for order: {} with status: {}", transactionId, request.getOrderId(), status);
        return savedPayment;
    }

    public Payment getStatus(String paymentId, String userId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "id", paymentId));

        if (!payment.getUserId().equals(userId)) {
            throw new BadRequestException("You are not authorized to view this payment.");
        }

        return payment;
    }
}
