package com.dendouser.repository;

import com.dendouser.model.Favorite;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends MongoRepository<Favorite, String> {

    List<Favorite> findByUserId(String userId);

    Optional<Favorite> findByUserIdAndMenuItemId(String userId, String menuItemId);

    void deleteByUserIdAndMenuItemId(String userId, String menuItemId);

    boolean existsByUserIdAndMenuItemId(String userId, String menuItemId);
}
