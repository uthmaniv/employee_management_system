package com.encentral.user.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class LoginResponse {
    private String userEmail;
    private String token;
}
