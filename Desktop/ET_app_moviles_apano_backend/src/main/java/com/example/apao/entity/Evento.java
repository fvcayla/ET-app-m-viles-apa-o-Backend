package com.example.apao.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "eventos")
public class Evento {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String titulo;
    
    @Column(length = 1000)
    private String descripcion;
    
    @Column(nullable = false)
    private String deporte;
    
    @Column(nullable = false)
    private String ubicacion;
    
    @Column(name = "fecha_evento")
    private Long fechaEvento; // Timestamp
    
    private String hora;
    
    @Column(name = "max_participantes")
    private Integer maxParticipantes;
    
    @Column(name = "participantes_actuales")
    private Integer participantesActuales;
    
    @Column(name = "organizador_id", nullable = false)
    private String organizadorId;
    
    @Column(name = "organizador_nombre", nullable = false)
    private String organizadorNombre;
    
    private String imagenUrl;
    
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    
    private String estado;
    
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (estado == null) {
            estado = "ACTIVO";
        }
        if (participantesActuales == null) {
            participantesActuales = 0;
        }
    }
    
    // Constructors
    public Evento() {}
    
    public Evento(String id, String titulo, String descripcion, String deporte, String ubicacion, Long fechaEvento, String hora, Integer maxParticipantes, Integer participantesActuales, String organizadorId, String organizadorNombre, String imagenUrl, LocalDateTime fechaCreacion, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.deporte = deporte;
        this.ubicacion = ubicacion;
        this.fechaEvento = fechaEvento;
        this.hora = hora;
        this.maxParticipantes = maxParticipantes;
        this.participantesActuales = participantesActuales;
        this.organizadorId = organizadorId;
        this.organizadorNombre = organizadorNombre;
        this.imagenUrl = imagenUrl;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getDeporte() { return deporte; }
    public void setDeporte(String deporte) { this.deporte = deporte; }
    
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    
    public Long getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(Long fechaEvento) { this.fechaEvento = fechaEvento; }
    
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
    
    public Integer getMaxParticipantes() { return maxParticipantes; }
    public void setMaxParticipantes(Integer maxParticipantes) { this.maxParticipantes = maxParticipantes; }
    
    public Integer getParticipantesActuales() { return participantesActuales; }
    public void setParticipantesActuales(Integer participantesActuales) { this.participantesActuales = participantesActuales; }
    
    public String getOrganizadorId() { return organizadorId; }
    public void setOrganizadorId(String organizadorId) { this.organizadorId = organizadorId; }
    
    public String getOrganizadorNombre() { return organizadorNombre; }
    public void setOrganizadorNombre(String organizadorNombre) { this.organizadorNombre = organizadorNombre; }
    
    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
    
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}

