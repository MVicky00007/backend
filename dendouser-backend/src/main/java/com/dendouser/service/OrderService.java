package com.dendouser.service;

import com.dendouser.dto.request.CreateOrderRequest;
import com.dendouser.dto.request.RateOrderRequest;
import com.dendouser.dto.response.OrderSummaryResponse;
import com.dendouser.exception.BadRequestException;
import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.*;
import com.dendouser.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;
    private final AddressRepository addressRepository;
    private final CouponService couponService;
    private final ReviewRepository reviewRepository;

    private static final double DELIVERY_FEE = 40.0;
    private static final double PLATFORM_FEE = 5.0;
    private static final double GST_RATE = 0.05; // 5%

    public Order createOrder(String userId, CreateOrderRequest request) {
        // Validate restaurant
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", request.getRestaurantId()));

        // Validate address
        Address address = addressRepository.findByIdAndUserId(request.getAddressId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", request.getAddressId()));

        // Build order items and calculate subtotal
        List<Order.OrderItem> orderItems = new ArrayList<>();
        double subtotal = 0.0;

        for (CreateOrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", itemRequest.getMenuItemId()));

            if (!menuItem.getRestaurantId().equals(request.getRestaurantId())) {
                throw new BadRequestException("Menu item " + menuItem.getName() + " does not belong to this restaurant.");
            }

            int qty = itemRequest.getQty() != null ? itemRequest.getQty() : 1;
            orderItems.add(Order.OrderItem.builder()
                    .menuItemId(menuItem.getId())
                    .name(menuItem.getName())
                    .qty(qty)
                    .price(menuItem.getPrice())
                    .build());

            subtotal += menuItem.getPrice() * qty;
        }

        // Apply coupon if provided
        double discount = 0.0;
        String appliedCoupon = null;
        if (request.getCouponCode() != null && !request.getCouponCode().isBlank()) {
            try {
                Coupon coupon = couponService.validate(request.getCouponCode(), subtotal);
                discount = coupon.getDiscountAmount();
                appliedCoupon = coupon.getCode();
            } catch (Exception e) {
                throw new BadRequestException("Coupon error: " + e.getMessage());
            }
        }

        // Calculate fees
        double deliveryFee = DELIVERY_FEE;
        double platformFee = PLATFORM_FEE;
        double gst = subtotal * GST_RATE;
        double tip = request.getTip() != null ? request.getTip() : 0.0;
        double total = subtotal - discount + deliveryFee + platformFee + gst + tip;

        // Build full address string
        String deliveryAddress = address.getFullAddress();
        if (address.getLandmark() != null && !address.getLandmark().isBlank()) {
            deliveryAddress += ", " + address.getLandmark();
        }

        Order order = Order.builder()
                .userId(userId)
                .restaurantId(restaurant.getId())
                .restaurantName(restaurant.getName())
                .items(orderItems)
                .status(Order.OrderStatus.PENDING)
                .totalAmount(total)
                .deliveryAddress(deliveryAddress)
                .paymentMethod(request.getPaymentMethod())
                .couponCode(appliedCoupon)
                .discount(discount)
                .deliveryFee(deliveryFee)
                .platformFee(platformFee)
                .gst(gst)
                .tip(tip)
                .build();

        return orderRepository.save(order);
    }

    public List<Order> getOrders(String userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Order getById(String orderId, String userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        if (!order.getUserId().equals(userId)) {
            throw new BadRequestException("You are not authorized to view this order.");
        }

        return order;
    }

    public Order cancelOrder(String orderId, String userId) {
        Order order = getById(orderId, userId);

        if (order.getStatus() == Order.OrderStatus.DELIVERED) {
            throw new BadRequestException("Cannot cancel a delivered order.");
        }
        if (order.getStatus() == Order.OrderStatus.CANCELLED) {
            throw new BadRequestException("Order is already cancelled.");
        }
        if (order.getStatus() == Order.OrderStatus.OUT_FOR_DELIVERY) {
            throw new BadRequestException("Cannot cancel an order that is out for delivery.");
        }

        order.setStatus(Order.OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Order rateOrder(String orderId, String userId, RateOrderRequest request) {
        Order order = getById(orderId, userId);

        if (order.getStatus() != Order.OrderStatus.DELIVERED) {
            throw new BadRequestException("You can only rate delivered orders.");
        }

        order.setFoodRating(request.getFoodRating());
        order.setDeliveryRating(request.getDeliveryRating());
        order.setReviewText(request.getReviewText());
        order.setUpdatedAt(LocalDateTime.now());

        // Save review
        Review review = Review.builder()
                .userId(userId)
                .restaurantId(order.getRestaurantId())
                .orderId(orderId)
                .foodRating(request.getFoodRating())
                .deliveryRating(request.getDeliveryRating())
                .reviewText(request.getReviewText())
                .build();
        reviewRepository.save(review);

        return orderRepository.save(order);
    }

    public Order updateStatus(String orderId, Order.OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        order.setStatus(newStatus);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Order.TrackingLocation getTracking(String orderId, String userId) {
        Order order = getById(orderId, userId);

        // Mock tracking location based on order status
        return switch (order.getStatus()) {
            case PENDING -> Order.TrackingLocation.builder()
                    .lat(12.9716)
                    .lng(77.5946)
                    .description("Order received, waiting for restaurant to confirm")
                    .build();
            case PREPARING -> Order.TrackingLocation.builder()
                    .lat(12.9720)
                    .lng(77.5950)
                    .description("Restaurant is preparing your food")
                    .build();
            case OUT_FOR_DELIVERY -> Order.TrackingLocation.builder()
                    .lat(12.9730 + new Random().nextDouble() * 0.01)
                    .lng(77.5960 + new Random().nextDouble() * 0.01)
                    .description("Delivery partner is on the way")
                    .build();
            case DELIVERED -> Order.TrackingLocation.builder()
                    .lat(12.9716)
                    .lng(77.5946)
                    .description("Order delivered successfully")
                    .build();
            case CANCELLED -> Order.TrackingLocation.builder()
                    .lat(0.0)
                    .lng(0.0)
                    .description("Order has been cancelled")
                    .build();
        };
    }

    public OrderSummaryResponse calculateSummary(String userId, CreateOrderRequest request) {
        double subtotal = 0.0;

        for (CreateOrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", itemRequest.getMenuItemId()));
            int qty = itemRequest.getQty() != null ? itemRequest.getQty() : 1;
            subtotal += menuItem.getPrice() * qty;
        }

        double discount = 0.0;
        String appliedCoupon = null;
        if (request.getCouponCode() != null && !request.getCouponCode().isBlank()) {
            try {
                Coupon coupon = couponService.validate(request.getCouponCode(), subtotal);
                discount = coupon.getDiscountAmount();
                appliedCoupon = coupon.getCode();
            } catch (Exception ignored) {}
        }

        double deliveryFee = DELIVERY_FEE;
        double platformFee = PLATFORM_FEE;
        double gst = subtotal * GST_RATE;
        double tip = request.getTip() != null ? request.getTip() : 0.0;
        double total = subtotal - discount + deliveryFee + platformFee + gst + tip;

        return OrderSummaryResponse.builder()
                .subtotal(subtotal)
                .deliveryFee(deliveryFee)
                .platformFee(platformFee)
                .gst(gst)
                .discount(discount)
                .tip(tip)
                .total(total)
                .couponCode(appliedCoupon)
                .build();
    }
}
