package com.dendouser.service;

import com.dendouser.exception.BadRequestException;
import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.Favorite;
import com.dendouser.model.MenuItem;
import com.dendouser.repository.FavoriteRepository;
import com.dendouser.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final MenuItemRepository menuItemRepository;

    public List<MenuItem> getFavorites(String userId) {
        List<Favorite> favorites = favoriteRepository.findByUserId(userId);
        return favorites.stream()
                .map(fav -> menuItemRepository.findById(fav.getMenuItemId()).orElse(null))
                .filter(item -> item != null)
                .toList();
    }

    public Favorite addFavorite(String userId, String menuItemId) {
        // Validate menu item exists
        menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", menuItemId));

        if (favoriteRepository.existsByUserIdAndMenuItemId(userId, menuItemId)) {
            throw new BadRequestException("Item is already in your favorites.");
        }

        Favorite favorite = Favorite.builder()
                .userId(userId)
                .menuItemId(menuItemId)
                .build();

        return favoriteRepository.save(favorite);
    }

    public void removeFavorite(String userId, String menuItemId) {
        if (!favoriteRepository.existsByUserIdAndMenuItemId(userId, menuItemId)) {
            throw new ResourceNotFoundException("Favorite item not found");
        }
        favoriteRepository.deleteByUserIdAndMenuItemId(userId, menuItemId);
    }
}
