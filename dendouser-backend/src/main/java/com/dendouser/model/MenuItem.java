package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "menu_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {

    @Id
    private String id;

    private String name;
    private String description;
    private Double price;
    private Double rating;
    private Boolean isVeg;
    private String imageUrl;
    private String category;
    private Boolean isBestseller;
    private Double originalPrice;
    private String restaurantId;
    private Details details;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Details {
        private String information;
        private String servingSize;
        private String temperature;
        private String dietaryPreference;
        private String nutritionalValue;
        private String disclaimer;
    }
}
