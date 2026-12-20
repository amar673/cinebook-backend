
package com.cinebook.dto;

public class AuthResponse {

    private String token;
    private String tokenType;
    private long expiresIn;
    private String email;
    private String role;

    public AuthResponse(
            String token,
            String tokenType,
            long expiresIn,
            String email,
            String role) {

        this.token = token;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.email = email;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
