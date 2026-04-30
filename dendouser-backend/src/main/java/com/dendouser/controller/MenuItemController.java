package com.dendouser.controller;

import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.MenuItem;
import com.dendouser.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<MenuItem>>> getAll(
            @RequestParam(required = false) String restaurantId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {
        List<MenuItem> items = menuItemService.getAll(restaurantId, category, search);
        return ResponseEntity.ok(ApiResponse.success(items));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MenuItem>> getById(@PathVariable String id) {
        MenuItem item = menuItemService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(item));
    }
}
