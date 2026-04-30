package com.dendouser.controller;

import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.Favorite;
import com.dendouser.model.MenuItem;
import com.dendouser.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    private String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MenuItem>>> getFavorites() {
        String userId = getCurrentUserId();
        List<MenuItem> favorites = favoriteService.getFavorites(userId);
        return ResponseEntity.ok(ApiResponse.success(favorites));
    }

    @PostMapping("/{menuItemId}")
    public ResponseEntity<ApiResponse<Favorite>> addFavorite(@PathVariable String menuItemId) {
        String userId = getCurrentUserId();
        Favorite favorite = favoriteService.addFavorite(userId, menuItemId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Added to favorites", favorite));
    }

    @DeleteMapping("/{menuItemId}")
    public ResponseEntity<ApiResponse<String>> removeFavorite(@PathVariable String menuItemId) {
        String userId = getCurrentUserId();
        favoriteService.removeFavorite(userId, menuItemId);
        return ResponseEntity.ok(ApiResponse.success("Removed from favorites", null));
    }
}
