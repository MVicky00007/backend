package com.dendouser.dto.request;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String name;
    private String email;
    private String gender;
    private String avatarUrl;
    private String dob;
}
