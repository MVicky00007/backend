package com.dendouser.controller;

import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.MenuItem;
import com.dendouser.model.Restaurant;
import com.dendouser.model.Review;
import com.dendouser.repository.ReviewRepository;
import com.dendouser.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final ReviewRepository reviewRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Restaurant>>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String tag) {
        List<Restaurant> restaurants = restaurantService.getAll(search, tag);
        return ResponseEntity.ok(ApiResponse.success(restaurants));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Restaurant>> getById(@PathVariable String id) {
        Restaurant restaurant = restaurantService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(restaurant));
    }

    @GetMapping("/{id}/menu")
    public ResponseEntity<ApiResponse<List<MenuItem>>> getMenu(@PathVariable String id) {
        List<MenuItem> menu = restaurantService.getMenu(id);
        return ResponseEntity.ok(ApiResponse.success(menu));
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<ApiResponse<List<Review>>> getReviews(@PathVariable String id) {
        List<Review> reviews = reviewRepository.findByRestaurantIdOrderByCreatedAtDesc(id);
        return ResponseEntity.ok(ApiResponse.success(reviews));
    }
}
