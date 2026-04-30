package com.dendouser.controller;

import com.dendouser.dto.response.ApiResponse;
import com.dendouser.model.Address;
import com.dendouser.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    private String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Address>>> getAll() {
        String userId = getCurrentUserId();
        List<Address> addresses = addressService.getAll(userId);
        return ResponseEntity.ok(ApiResponse.success(addresses));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Address>> create(@RequestBody Address address) {
        String userId = getCurrentUserId();
        Address created = addressService.create(userId, address);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Address added successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Address>> update(
            @PathVariable String id,
            @RequestBody Address address) {
        String userId = getCurrentUserId();
        Address updated = addressService.update(userId, id, address);
        return ResponseEntity.ok(ApiResponse.success("Address updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String userId = getCurrentUserId();
        addressService.delete(userId, id);
        return ResponseEntity.ok(ApiResponse.success("Address deleted successfully", null));
    }
}
