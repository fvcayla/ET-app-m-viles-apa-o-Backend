package com.example.apao.controller;

import com.example.apao.dto.*;
import com.example.apao.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "*")
public class EventoController {
    
    @Autowired
    private EventoService eventoService;
    
    @GetMapping
    public ResponseEntity<List<EventResponse>> obtenerEventos() {
        List<EventResponse> eventos = eventoService.obtenerTodosLosEventos();
        return ResponseEntity.ok(eventos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerEvento(@PathVariable String id) {
        try {
            EventResponse evento = eventoService.obtenerEvento(id);
            return ResponseEntity.ok(evento);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @PostMapping
    public ResponseEntity<?> crearEvento(@RequestBody EventRequest request) {
        try {
            EventResponse evento = eventoService.crearEvento(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(evento);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarEvento(
            @PathVariable String id,
            @RequestBody EventRequest request) {
        try {
            EventResponse evento = eventoService.actualizarEvento(id, request);
            return ResponseEntity.ok(evento);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarEvento(@PathVariable String id) {
        try {
            eventoService.eliminarEvento(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    // ==================== LIKES ====================
    
    @PostMapping("/{eventoId}/likes")
    public ResponseEntity<?> darLike(
            @PathVariable String eventoId,
            @RequestBody LikeRequest request) {
        try {
            eventoService.darLike(eventoId, request);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @DeleteMapping("/{eventoId}/likes/{usuarioId}")
    public ResponseEntity<?> quitarLike(
            @PathVariable String eventoId,
            @PathVariable String usuarioId) {
        try {
            eventoService.quitarLike(eventoId, usuarioId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @GetMapping("/{eventoId}/likes")
    public ResponseEntity<List<String>> obtenerLikes(@PathVariable String eventoId) {
        List<String> likes = eventoService.obtenerLikes(eventoId);
        return ResponseEntity.ok(likes);
    }
    
    // ==================== COMENTARIOS ====================
    
    @PostMapping("/{eventoId}/comentarios")
    public ResponseEntity<?> agregarComentario(
            @PathVariable String eventoId,
            @RequestBody CommentRequest request) {
        try {
            CommentResponse comentario = eventoService.agregarComentario(eventoId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(comentario);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @GetMapping("/{eventoId}/comentarios")
    public ResponseEntity<List<CommentResponse>> obtenerComentarios(@PathVariable String eventoId) {
        List<CommentResponse> comentarios = eventoService.obtenerComentarios(eventoId);
        return ResponseEntity.ok(comentarios);
    }
}




