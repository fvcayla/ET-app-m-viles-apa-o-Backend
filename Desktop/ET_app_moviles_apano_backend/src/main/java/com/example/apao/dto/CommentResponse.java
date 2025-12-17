package com.example.apao.dto;

public class CommentResponse {
    private String id;
    private String userId;
    private String userName;
    private String text;
    private Long timestamp;
    
    // Constructors
    public CommentResponse() {}
    
    public CommentResponse(String id, String userId, String userName, String text, Long timestamp) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.text = text;
        this.timestamp = timestamp;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    
    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
}

