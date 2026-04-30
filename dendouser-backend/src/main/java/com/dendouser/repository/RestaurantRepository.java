package com.dendouser.repository;

import com.dendouser.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends MongoRepository<Restaurant, String> {

    List<Restaurant> findByTagsContaining(String tag);

    List<Restaurant> findByNameContainingIgnoreCase(String name);

    List<Restaurant> findByIsVeg(Boolean isVeg);
}
