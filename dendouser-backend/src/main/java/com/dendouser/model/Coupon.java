package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "coupons")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {

    @Id
    private String id;

    private String code;
    private Double discountAmount;
    private String description;
    private Double minOrderAmount;
    private Boolean isActive;
    private LocalDateTime expiresAt;
}
