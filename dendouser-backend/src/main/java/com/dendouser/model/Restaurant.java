package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "restaurants")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {

    @Id
    private String id;

    private String name;
    private List<String> tags;
    private String priceRange;
    private Double rating;
    private Integer deliveryTime;
    private Double distance;
    private String offer;
    private Boolean isVeg;
    private String imageUrl;
    private String address;
    private Location location;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Location {
        private Double lat;
        private Double lng;
    }
}
