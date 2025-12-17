package com.example.apao.repository;

import com.example.apao.entity.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, String> {
    
    List<Evento> findAllByOrderByFechaCreacionDesc();
    
    List<Evento> findByOrganizadorIdOrderByFechaCreacionDesc(String organizadorId);
    
    List<Evento> findByDeporteOrderByFechaEventoAsc(String deporte);
}




