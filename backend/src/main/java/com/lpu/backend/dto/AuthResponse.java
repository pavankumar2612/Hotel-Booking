package com.lpu.backend.dto;

import com.lpu.backend.model.User;

public class AuthResponse {
    private String token;
    private UserDto user;
    private String message;

    public AuthResponse() {
    }

    public AuthResponse(String token, UserDto user, String message) {
        this.token = token;
        this.user = user;
        this.message = message;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public UserDto getUser() { return user; }
    public void setUser(UserDto user) { this.user = user; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public static class UserDto {
        private Long id;
        private String name;
        private String email;
        private Integer loyaltyPoints;
        private String tier;

        public UserDto() {
        }

        public UserDto(Long id, String name, String email, Integer loyaltyPoints, String tier) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.loyaltyPoints = loyaltyPoints;
            this.tier = tier;
        }

        public static UserDto fromEntity(User user) {
            return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getLoyaltyPoints(), user.getTier() != null ? user.getTier().name() : "BRONZE");
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Integer getLoyaltyPoints() { return loyaltyPoints; }
        public void setLoyaltyPoints(Integer loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
    }
}
