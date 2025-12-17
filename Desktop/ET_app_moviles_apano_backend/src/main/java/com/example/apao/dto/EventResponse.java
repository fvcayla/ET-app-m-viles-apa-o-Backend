package com.example.apao.dto;

import java.util.List;

public class EventResponse {
    private String id;
    private String title;
    private String description;
    private String sport;
    private String location;
    private Long date;
    private String time;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private String organizerId;
    private String organizerName;
    private String imageUrl;
    private List<String> likes;
    private List<CommentResponse> comments;
    
    // Constructors
    public EventResponse() {}
    
    public EventResponse(String id, String title, String description, String sport, String location, Long date, String time, Integer maxParticipants, Integer currentParticipants, String organizerId, String organizerName, String imageUrl, List<String> likes, List<CommentResponse> comments) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.sport = sport;
        this.location = location;
        this.date = date;
        this.time = time;
        this.maxParticipants = maxParticipants;
        this.currentParticipants = currentParticipants;
        this.organizerId = organizerId;
        this.organizerName = organizerName;
        this.imageUrl = imageUrl;
        this.likes = likes;
        this.comments = comments;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Long getDate() { return date; }
    public void setDate(Long date) { this.date = date; }
    
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    
    public Integer getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(Integer maxParticipants) { this.maxParticipants = maxParticipants; }
    
    public Integer getCurrentParticipants() { return currentParticipants; }
    public void setCurrentParticipants(Integer currentParticipants) { this.currentParticipants = currentParticipants; }
    
    public String getOrganizerId() { return organizerId; }
    public void setOrganizerId(String organizerId) { this.organizerId = organizerId; }
    
    public String getOrganizerName() { return organizerName; }
    public void setOrganizerName(String organizerName) { this.organizerName = organizerName; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public List<String> getLikes() { return likes; }
    public void setLikes(List<String> likes) { this.likes = likes; }
    
    public List<CommentResponse> getComments() { return comments; }
    public void setComments(List<CommentResponse> comments) { this.comments = comments; }
}

