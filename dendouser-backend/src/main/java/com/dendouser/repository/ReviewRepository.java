package com.dendouser.repository;

import com.dendouser.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends MongoRepository<Review, String> {

    List<Review> findByRestaurantId(String restaurantId);

    List<Review> findByUserId(String userId);

    Optional<Review> findByOrderId(String orderId);

    List<Review> findByRestaurantIdOrderByCreatedAtDesc(String restaurantId);
}
