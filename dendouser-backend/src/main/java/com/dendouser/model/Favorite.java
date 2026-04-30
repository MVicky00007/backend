package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "favorites")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Favorite {

    @Id
    private String id;

    private String userId;
    private String menuItemId;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
