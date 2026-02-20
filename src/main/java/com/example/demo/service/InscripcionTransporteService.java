package com.example.demo.service;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.modelo.EstadoInscripcion;
import com.example.demo.modelo.InscripcionTransporte;
import com.example.demo.repository.InscripcionTransporteRepository;

@Service
public class InscripcionTransporteService {

    @Autowired
    private InscripcionTransporteRepository inscripcionRepo;
    

    // Crear inscripcion (conductores se apuntan)
    public InscripcionTransporte inscribirse(InscripcionTransporte inscripcion) {
        inscripcion.setEstado(EstadoInscripcion.PENDIENTE);
        inscripcion.setFechaInscripcion(LocalDateTime.now());
        return inscripcionRepo.save(inscripcion);
    }

    // Listar por mercancia (para que la empresa vea quien se apunto)
    public List<InscripcionTransporte> obtenerPorMercancia(String mercanciaId) {
        return inscripcionRepo.findByMercanciaId(mercanciaId);
    }
    
    // Obtener una por ID
    public InscripcionTransporte obtenerPorId(String id) {
        return inscripcionRepo.findById(id).orElse(null);
    }
    
    // Guardar/Actualizar 
    public InscripcionTransporte guardar(InscripcionTransporte i) {
        return inscripcionRepo.save(i);
    }
    
    // Borrar 
    public void borrar(String id) {
        inscripcionRepo.deleteById(id);
    }
}
