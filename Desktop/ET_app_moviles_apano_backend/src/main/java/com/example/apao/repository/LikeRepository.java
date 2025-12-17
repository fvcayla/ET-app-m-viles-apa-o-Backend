package com.example.apao.repository;

import com.example.apao.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, String> {
    
    List<Like> findByEventoId(String eventoId);
    
    Optional<Like> findByEventoIdAndUsuarioId(String eventoId, String usuarioId);
    
    boolean existsByEventoIdAndUsuarioId(String eventoId, String usuarioId);
    
    void deleteByEventoIdAndUsuarioId(String eventoId, String usuarioId);
    
    long countByEventoId(String eventoId);
}




