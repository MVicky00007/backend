package com.dendouser.service;

import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.MenuItem;
import com.dendouser.model.Restaurant;
import com.dendouser.repository.MenuItemRepository;
import com.dendouser.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;

    public List<Restaurant> getAll(String search, String tag) {
        if (search != null && !search.isBlank()) {
            return restaurantRepository.findByNameContainingIgnoreCase(search);
        }
        if (tag != null && !tag.isBlank()) {
            return restaurantRepository.findByTagsContaining(tag);
        }
        return restaurantRepository.findAll();
    }

    public Restaurant getById(String id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));
    }

    public List<MenuItem> getMenu(String restaurantId) {
        getById(restaurantId); // Validate restaurant exists
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
}
