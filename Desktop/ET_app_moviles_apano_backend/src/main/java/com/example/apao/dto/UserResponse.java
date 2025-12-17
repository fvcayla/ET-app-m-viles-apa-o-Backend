package com.example.apao.dto;

public class UserResponse {
    private String id;
    private String email;
    private String name;
    private String profileImage;
    private String bio;
    
    // Constructors
    public UserResponse() {}
    
    public UserResponse(String id, String email, String name, String profileImage, String bio) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.profileImage = profileImage;
        this.bio = bio;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}

