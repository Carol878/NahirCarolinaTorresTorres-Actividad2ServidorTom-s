package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.modelo.EstadoMercancia;
import com.example.demo.modelo.Mercancia;
import com.example.demo.repository.MercanciaRepository;

@Service
public class MercanciasService {

    @Autowired
    private MercanciaRepository mercanciaRepository;

    // Crear o Actualizar
    public Mercancia guardarMercancia(Mercancia mercancia) {
        mercancia.setEstado(EstadoMercancia.PENDIENTE);
        return mercanciaRepository.save(mercancia);
    }

    // Leer todas
    public List<Mercancia> obtenerTodas() {
        return mercanciaRepository.findAll();
    }

    // Leer solo disponibles (conductores)
    public List<Mercancia> obtenerDisponibles() {
        return mercanciaRepository.findByEstado(EstadoMercancia.PENDIENTE);
    }
    
    // Leer una por ID
    public Mercancia obtenerPorId(String id) {
        return mercanciaRepository.findById(id).orElse(null);
    }

    // Borrar
    public void borrarMercancia(String id) {
        mercanciaRepository.deleteById(id);
    }
    
    public List<Mercancia> buscar(String origen, String destino, Double pesoMax) {
        if (origen != null && !origen.isEmpty()) {
            return mercanciaRepository.findByOrigen(origen);
        }
        if (destino != null && !destino.isEmpty()) {
            return mercanciaRepository.findByDestino(destino);
        }
        if (pesoMax != null) {
            return mercanciaRepository.findByPesoKgLessThanEqual(pesoMax);
        }
        return obtenerTodas(); // Si no hay filtros, devolvemos todo
    }
}
