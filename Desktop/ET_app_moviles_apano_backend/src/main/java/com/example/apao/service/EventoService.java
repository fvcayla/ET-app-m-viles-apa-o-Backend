package com.example.apao.service;

import com.example.apao.dto.*;
import com.example.apao.entity.*;
import com.example.apao.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EventoService {
    
    @Autowired
    private EventoRepository eventoRepository;
    
    @Autowired
    private LikeRepository likeRepository;
    
    @Autowired
    private ComentarioRepository comentarioRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public List<EventResponse> obtenerTodosLosEventos() {
        return eventoRepository.findAllByOrderByFechaCreacionDesc().stream()
            .map(this::toEventResponse)
            .collect(Collectors.toList());
    }
    
    public EventResponse obtenerEvento(String id) {
        Evento evento = eventoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
        
        return toEventResponse(evento);
    }
    
    public EventResponse crearEvento(EventRequest request) {
        Evento evento = new Evento();
        evento.setId(UUID.randomUUID().toString());
        evento.setTitulo(request.getTitle());
        evento.setDescripcion(request.getDescription());
        evento.setDeporte(request.getSport());
        evento.setUbicacion(request.getLocation());
        evento.setFechaEvento(request.getDate());
        evento.setHora(request.getTime());
        evento.setMaxParticipantes(request.getMaxParticipants());
        evento.setParticipantesActuales(0);
        evento.setOrganizadorId(request.getOrganizerId());
        evento.setOrganizadorNombre(request.getOrganizerName());
        evento.setImagenUrl(null);
        
        evento = eventoRepository.save(evento);
        
        return toEventResponse(evento);
    }
    
    public EventResponse actualizarEvento(String id, EventRequest request) {
        Evento evento = eventoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
        
        evento.setTitulo(request.getTitle());
        evento.setDescripcion(request.getDescription());
        evento.setDeporte(request.getSport());
        evento.setUbicacion(request.getLocation());
        evento.setFechaEvento(request.getDate());
        evento.setHora(request.getTime());
        evento.setMaxParticipantes(request.getMaxParticipants());
        
        evento = eventoRepository.save(evento);
        
        return toEventResponse(evento);
    }
    
    @Transactional
    public void eliminarEvento(String id) {
        if (!eventoRepository.existsById(id)) {
            throw new RuntimeException("Evento no encontrado");
        }
        
        // Eliminar likes asociados
        likeRepository.deleteAll(likeRepository.findByEventoId(id));
        
        // Eliminar comentarios asociados
        comentarioRepository.deleteAll(comentarioRepository.findByEventoIdOrderByTimestampDesc(id));
        
        // Eliminar evento
        eventoRepository.deleteById(id);
    }
    
    @Transactional
    public void darLike(String eventoId, LikeRequest request) {
        // Verificar que el evento existe
        if (!eventoRepository.existsById(eventoId)) {
            throw new RuntimeException("Evento no encontrado");
        }
        
        // Verificar si ya existe el like
        if (likeRepository.existsByEventoIdAndUsuarioId(eventoId, request.getUsuarioId())) {
            throw new RuntimeException("El usuario ya dio like a este evento");
        }
        
        // Crear like
        Like like = new Like();
        like.setId(UUID.randomUUID().toString());
        like.setEventoId(eventoId);
        like.setUsuarioId(request.getUsuarioId());
        
        likeRepository.save(like);
    }
    
    @Transactional
    public void quitarLike(String eventoId, String usuarioId) {
        if (!likeRepository.existsByEventoIdAndUsuarioId(eventoId, usuarioId)) {
            throw new RuntimeException("Like no encontrado");
        }
        
        likeRepository.deleteByEventoIdAndUsuarioId(eventoId, usuarioId);
    }
    
    public List<String> obtenerLikes(String eventoId) {
        return likeRepository.findByEventoId(eventoId).stream()
            .map(Like::getUsuarioId)
            .collect(Collectors.toList());
    }
    
    public CommentResponse agregarComentario(String eventoId, CommentRequest request) {
        // Verificar que el evento existe
        if (!eventoRepository.existsById(eventoId)) {
            throw new RuntimeException("Evento no encontrado");
        }
        
        Comentario comentario = new Comentario();
        comentario.setId(UUID.randomUUID().toString());
        comentario.setEventoId(eventoId);
        comentario.setUsuarioId(request.getUserId());
        comentario.setUsuarioNombre(request.getUserName());
        comentario.setTexto(request.getText());
        
        comentario = comentarioRepository.save(comentario);
        
        return new CommentResponse(
            comentario.getId(),
            comentario.getUsuarioId(),
            comentario.getUsuarioNombre(),
            comentario.getTexto(),
            comentario.getTimestamp()
        );
    }
    
    public List<CommentResponse> obtenerComentarios(String eventoId) {
        return comentarioRepository.findByEventoIdOrderByTimestampDesc(eventoId).stream()
            .map(c -> new CommentResponse(
                c.getId(),
                c.getUsuarioId(),
                c.getUsuarioNombre(),
                c.getTexto(),
                c.getTimestamp()
            ))
            .collect(Collectors.toList());
    }
    
    private EventResponse toEventResponse(Evento evento) {
        // Obtener likes
        List<String> likes = likeRepository.findByEventoId(evento.getId()).stream()
            .map(Like::getUsuarioId)
            .collect(Collectors.toList());
        
        // Obtener comentarios
        List<CommentResponse> comentarios = comentarioRepository
            .findByEventoIdOrderByTimestampDesc(evento.getId()).stream()
            .map(c -> new CommentResponse(
                c.getId(),
                c.getUsuarioId(),
                c.getUsuarioNombre(),
                c.getTexto(),
                c.getTimestamp()
            ))
            .collect(Collectors.toList());
        
        return new EventResponse(
            evento.getId(),
            evento.getTitulo(),
            evento.getDescripcion(),
            evento.getDeporte(),
            evento.getUbicacion(),
            evento.getFechaEvento(),
            evento.getHora(),
            evento.getMaxParticipantes(),
            evento.getParticipantesActuales(),
            evento.getOrganizadorId(),
            evento.getOrganizadorNombre(),
            evento.getImagenUrl(),
            likes,
            comentarios
        );
    }
}

