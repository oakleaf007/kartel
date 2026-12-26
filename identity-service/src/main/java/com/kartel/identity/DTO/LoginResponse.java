package com.kartel.identity.DTO;

import java.util.Set;

public class LoginResponse {

    private String accessToken;
    private String tokenType;
    private long expiresIn;
    private Set<String> roles;

    public LoginResponse(
            String accessToken,
            String tokenType,
            long expiresIn,
            Set<String> roles) {

        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.roles = roles;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public Set<String> getRoles() {
        return roles;
    }
}