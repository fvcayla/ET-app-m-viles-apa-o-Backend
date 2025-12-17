package com.example.apao.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "comentarios")
public class Comentario {
    
    @Id
    private String id;
    
    @Column(name = "evento_id", nullable = false)
    private String eventoId;
    
    @Column(name = "usuario_id", nullable = false)
    private String usuarioId;
    
    @Column(name = "usuario_nombre", nullable = false)
    private String usuarioNombre;
    
    @Column(nullable = false, length = 500)
    private String texto;
    
    @Column(name = "timestamp")
    private Long timestamp;
    
    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = System.currentTimeMillis();
        }
    }
    
    // Constructors
    public Comentario() {}
    
    public Comentario(String id, String eventoId, String usuarioId, String usuarioNombre, String texto, Long timestamp) {
        this.id = id;
        this.eventoId = eventoId;
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.texto = texto;
        this.timestamp = timestamp;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEventoId() { return eventoId; }
    public void setEventoId(String eventoId) { this.eventoId = eventoId; }
    
    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }
    
    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }
    
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    
    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
}

