package com.info.letsplay.dto;

public class AuthResponse {
    private String token;
    private String id;
    private String email;
    private String name;
    private String role;
    
    public AuthResponse(String token, String id, String email, String name, String role) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.name = name;
        this.role = role;
    }
    
    public String getToken() { return token; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getRole() { return role; }
}
