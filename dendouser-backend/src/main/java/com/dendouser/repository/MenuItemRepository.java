package com.dendouser.repository;

import com.dendouser.model.MenuItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends MongoRepository<MenuItem, String> {

    List<MenuItem> findByRestaurantId(String restaurantId);

    List<MenuItem> findByCategory(String category);

    List<MenuItem> findByNameContainingIgnoreCase(String name);

    List<MenuItem> findByRestaurantIdAndCategory(String restaurantId, String category);

    List<MenuItem> findByIsBestseller(Boolean isBestseller);

    List<MenuItem> findByRestaurantIdAndIsBestseller(String restaurantId, Boolean isBestseller);
}
