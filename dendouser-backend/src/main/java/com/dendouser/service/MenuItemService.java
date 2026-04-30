package com.dendouser.service;

import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.MenuItem;
import com.dendouser.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public List<MenuItem> getByRestaurant(String restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public MenuItem getById(String id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
    }

    public List<MenuItem> search(String query) {
        return menuItemRepository.findByNameContainingIgnoreCase(query);
    }

    public List<MenuItem> getByCategory(String category) {
        return menuItemRepository.findByCategory(category);
    }

    public List<MenuItem> getAll(String restaurantId, String category, String search) {
        if (search != null && !search.isBlank()) {
            return menuItemRepository.findByNameContainingIgnoreCase(search);
        }
        if (restaurantId != null && category != null) {
            return menuItemRepository.findByRestaurantIdAndCategory(restaurantId, category);
        }
        if (restaurantId != null) {
            return menuItemRepository.findByRestaurantId(restaurantId);
        }
        if (category != null) {
            return menuItemRepository.findByCategory(category);
        }
        return menuItemRepository.findAll();
    }
}
