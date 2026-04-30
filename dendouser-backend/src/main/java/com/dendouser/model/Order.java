package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    private String id;

    private String userId;
    private String restaurantId;
    private String restaurantName;
    private List<OrderItem> items;
    private OrderStatus status;
    private Double totalAmount;
    private String deliveryAddress;
    private String paymentMethod;
    private String paymentId;
    private String couponCode;
    private Double discount;
    private Double deliveryFee;
    private Double platformFee;
    private Double gst;
    private Double tip;
    private Integer foodRating;
    private Integer deliveryRating;
    private String reviewText;
    private TrackingLocation trackingLocation;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;

    public enum OrderStatus {
        PENDING, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OrderItem {
        private String menuItemId;
        private String name;
        private Integer qty;
        private Double price;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TrackingLocation {
        private Double lat;
        private Double lng;
        private String description;
    }
}
