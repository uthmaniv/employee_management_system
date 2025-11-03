package com.encentral.user.model;

public record LoginRequest(
    String username,
    String password
) {
}
