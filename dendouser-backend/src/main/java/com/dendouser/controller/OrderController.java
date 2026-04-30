package com.dendouser.controller;

import com.dendouser.dto.request.CreateOrderRequest;
import com.dendouser.dto.request.RateOrderRequest;
import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.Order;
import com.dendouser.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        String userId = getCurrentUserId();
        Order order = orderService.createOrder(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order placed successfully", order));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getOrders() {
        String userId = getCurrentUserId();
        List<Order> orders = orderService.getOrders(userId);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Order>> getById(@PathVariable String id) {
        String userId = getCurrentUserId();
        Order order = orderService.getById(id, userId);
        return ResponseEntity.ok(ApiResponse.success(order));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<Order>> cancelOrder(@PathVariable String id) {
        String userId = getCurrentUserId();
        Order order = orderService.cancelOrder(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Order cancelled successfully", order));
    }

    @PutMapping("/{id}/rate")
    public ResponseEntity<ApiResponse<Order>> rateOrder(
            @PathVariable String id,
            @Valid @RequestBody RateOrderRequest request) {
        String userId = getCurrentUserId();
        Order order = orderService.rateOrder(id, userId, request);
        return ResponseEntity.ok(ApiResponse.success("Rating submitted successfully", order));
    }

    @GetMapping("/{id}/tracking")
    public ResponseEntity<ApiResponse<Order.TrackingLocation>> getTracking(@PathVariable String id) {
        String userId = getCurrentUserId();
        Order.TrackingLocation location = orderService.getTracking(id, userId);
        return ResponseEntity.ok(ApiResponse.success(location));
    }
}
