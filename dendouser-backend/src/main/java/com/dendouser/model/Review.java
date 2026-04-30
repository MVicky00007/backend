package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "reviews")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    private String id;

    private String userId;
    private String restaurantId;
    private String orderId;
    private Integer foodRating;
    private Integer deliveryRating;
    private String reviewText;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
