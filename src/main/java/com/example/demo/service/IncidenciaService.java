package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modelo.Camion;
import com.example.demo.modelo.Incidencia;
import com.example.demo.modelo.Usuario;
import com.example.demo.repository.CamionRepository;
import com.example.demo.repository.IncidenciaRepository;
import com.example.demo.repository.UsuarioRepository;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository incidenciaRepo;
    
    @Autowired
    private UsuarioRepository usuarioRepo; // Para encontrar al conductor
    
    @Autowired
    private CamionRepository camionRepo;   // Para encontrar camiones

    public Incidencia reportar(Incidencia incidencia) {
        if (incidencia.getFecha() == null) {
            incidencia.setFecha(LocalDateTime.now());
        }
        if (incidencia.getEstado() == null) {
            incidencia.setEstado("ABIERTA");
        }
        return incidenciaRepo.save(incidencia);
    }

    public List<Incidencia> listarTodas() {
        return incidenciaRepo.findAll();
    }
    
    public Incidencia obtenerPorId(String id) {
        return incidenciaRepo.findById(id).orElse(null);
    }
    
    public void borrar(String id) {
        incidenciaRepo.deleteById(id);
    }
    
    public List<Incidencia> listarIncidenciasRecientes(String emailConductor) {
        // 1. Buscamos al usuario conductor
        Usuario conductor = usuarioRepo.findByEmail(emailConductor)
                .orElseThrow(() -> new RuntimeException("Conductor no encontrado"));

        // 2. Buscamos todos los camiones que pertenecen a ese conductor
        List<Camion> misCamiones = camionRepo.findByConductor(conductor);
        
        // 3. Calculamos la fecha (hace 1 mes exacto)
        LocalDateTime fechaLimite = LocalDateTime.now().minusMonths(1);
        
        // 4. Recorremos sus camiones y buscamos incidencias recientes
        List<Incidencia> resultado = new ArrayList<>();
        
        for (Camion c : misCamiones) {
            resultado.addAll(incidenciaRepo.findByCamionAndFechaAfter(c, fechaLimite));
        }
        
        return resultado;
    }
}