package com.dendouser.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {

    @NotBlank(message = "Restaurant ID is required")
    private String restaurantId;

    @NotEmpty(message = "Order must have at least one item")
    private List<OrderItemRequest> items;

    @NotBlank(message = "Address ID is required")
    private String addressId;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    private String couponCode;

    private Double tip;

    @Data
    public static class OrderItemRequest {
        @NotBlank(message = "Menu item ID is required")
        private String menuItemId;

        private Integer qty;
    }
}
