package com.example.apao.service;

import com.example.apao.dto.LoginRequest;
import com.example.apao.dto.UserRequest;
import com.example.apao.dto.UserResponse;
import com.example.apao.entity.Usuario;
import com.example.apao.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public UserResponse registrarUsuario(UserRequest request) {
        // Verificar si el email ya existe
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Este email ya está registrado");
        }
        
        // Crear nuevo usuario
        Usuario usuario = new Usuario();
        usuario.setId(UUID.randomUUID().toString());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword());
        usuario.setName(request.getName());
        usuario.setProfileImage(request.getProfileImage());
        usuario.setBio(request.getBio());
        
        usuario = usuarioRepository.save(usuario);
        
        return toUserResponse(usuario);
    }
    
    public UserResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmailAndPassword(
            request.getEmail(), 
            request.getPassword()
        ).orElseThrow(() -> new RuntimeException("Email o contraseña incorrectos"));
        
        return toUserResponse(usuario);
    }
    
    public UserResponse obtenerUsuario(String id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        return toUserResponse(usuario);
    }
    
    public UserResponse actualizarUsuario(String id, UserRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        usuario.setName(request.getName());
        usuario.setProfileImage(request.getProfileImage());
        usuario.setBio(request.getBio());
        
        // Si se cambia el email, verificar que no exista
        if (!usuario.getEmail().equals(request.getEmail())) {
            if (usuarioRepository.existsByEmail(request.getEmail())) {
                throw new RuntimeException("Este email ya está registrado");
            }
            usuario.setEmail(request.getEmail());
        }
        
        // Si se proporciona nueva contraseña, actualizarla
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            usuario.setPassword(request.getPassword());
        }
        
        usuario = usuarioRepository.save(usuario);
        
        return toUserResponse(usuario);
    }
    
    private UserResponse toUserResponse(Usuario usuario) {
        return new UserResponse(
            usuario.getId(),
            usuario.getEmail(),
            usuario.getName(),
            usuario.getProfileImage(),
            usuario.getBio()
        );
    }
}




