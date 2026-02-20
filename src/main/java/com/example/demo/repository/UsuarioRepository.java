package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.modelo.Rol;
import com.example.demo.modelo.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
    Optional<Usuario> findByEmail(String email);
    
    // Listar usuarios por rol 
    List<Usuario> findByRol(Rol rol);
    
    // Verifica si existe 
    boolean existsByEmail(String email);
}
