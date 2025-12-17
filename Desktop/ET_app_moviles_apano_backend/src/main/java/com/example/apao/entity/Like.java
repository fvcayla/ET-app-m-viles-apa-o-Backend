package com.example.apao.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "likes")
public class Like {
    
    @Id
    private String id;
    
    @Column(name = "evento_id", nullable = false)
    private String eventoId;
    
    @Column(name = "usuario_id", nullable = false)
    private String usuarioId;
    
    @Column(name = "fecha_like")
    private LocalDateTime fechaLike;
    
    @PrePersist
    protected void onCreate() {
        fechaLike = LocalDateTime.now();
    }
    
    // Constructors
    public Like() {}
    
    public Like(String id, String eventoId, String usuarioId, LocalDateTime fechaLike) {
        this.id = id;
        this.eventoId = eventoId;
        this.usuarioId = usuarioId;
        this.fechaLike = fechaLike;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEventoId() { return eventoId; }
    public void setEventoId(String eventoId) { this.eventoId = eventoId; }
    
    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }
    
    public LocalDateTime getFechaLike() { return fechaLike; }
    public void setFechaLike(LocalDateTime fechaLike) { this.fechaLike = fechaLike; }
}

