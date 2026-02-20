package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.example.demo.modelo.InscripcionTransporte;
import com.example.demo.service.InscripcionTransporteService;

@RestController 
@RequestMapping("/api/inscripciones")
public class InscriocionTransporteController {
	
	@Autowired
    private InscripcionTransporteService inscripcionService;

    // 1. Inscribirse (CONDUCTOR)
    @PostMapping
    @PreAuthorize("hasRole('CONDUCTOR')")
    public ResponseEntity<InscripcionTransporte> inscribirse(@RequestBody InscripcionTransporte inscripcion) {
        return ResponseEntity.ok(inscripcionService.inscribirse(inscripcion));
    }
	
    // 2. Obtener por ID (Cualquiera autenticado)
    @GetMapping("/{id}")
    public ResponseEntity<InscripcionTransporte> obtenerPorId(@PathVariable String id) {
        InscripcionTransporte inscripcion = inscripcionService.obtenerPorId(id);
        return (inscripcion != null) ? ResponseEntity.ok(inscripcion) : ResponseEntity.notFound().build();
    }
    
    // 3. Aceptar/Rechazar (EMPRESA)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('EMPRESA')")
    public ResponseEntity<InscripcionTransporte> responderInscripcion(@PathVariable String id, @RequestBody InscripcionTransporte datosNuevos) {
        InscripcionTransporte inscripcion = inscripcionService.obtenerPorId(id);
        
        if (inscripcion != null) {
            // Actualizamos el estado
            inscripcion.setEstado(datosNuevos.getEstado());
            return ResponseEntity.ok(inscripcionService.guardar(inscripcion));
        }
        return ResponseEntity.notFound().build();
    }
    
    // 4. Borrar 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable String id) {
        inscripcionService.borrar(id); 
        return ResponseEntity.noContent().build();
    }
}