package com.example.apao.repository;

import com.example.apao.entity.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, String> {
    
    List<Comentario> findByEventoIdOrderByTimestampDesc(String eventoId);
    
    long countByEventoId(String eventoId);
}




