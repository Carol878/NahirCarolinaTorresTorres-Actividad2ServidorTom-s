package com.example.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.modelo.Camion;
import com.example.demo.modelo.InscripcionTransporte;

public interface InscripcionTransporteRepository extends MongoRepository<InscripcionTransporte, String> {
    
    // Listar inscripciones a una mercancia
    List<InscripcionTransporte> findByMercanciaId(String mercanciaId);
    
    // Ver inscripciones de un camión especifico
    List<InscripcionTransporte> findByCamion(Camion camion);
}

