package com.berk.clientportal.auth.dto;

public class AuthResponse {

    private String email;

    public AuthResponse(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

}
