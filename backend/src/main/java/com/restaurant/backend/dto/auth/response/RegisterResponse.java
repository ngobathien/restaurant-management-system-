package com.restaurant.backend.dto.auth.response;

import com.restaurant.backend.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponse {
    private Long userAccountId;
    private String username;
    private String email;
    private String fullName;
    private String phoneNumber;
    private UserStatus userStatus;


}
