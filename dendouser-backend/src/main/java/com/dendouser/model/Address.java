package com.dendouser.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "addresses")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    private String id;

    private String userId;
    private AddressType type;
    private String label;
    private String fullAddress;
    private String landmark;
    private Double lat;
    private Double lng;

    public enum AddressType {
        HOME, WORK, OTHER
    }
}
