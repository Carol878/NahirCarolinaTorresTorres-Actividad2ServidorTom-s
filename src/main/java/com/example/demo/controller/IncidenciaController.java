package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.modelo.Incidencia;
import com.example.demo.service.IncidenciaService;

@RestController 
@RequestMapping("/api/incidencias")
public class IncidenciaController {
	
	@Autowired
    private IncidenciaService incidenciaService;

    // 1. Crear Incidencia
    @PostMapping
    public ResponseEntity<Incidencia> crear(@RequestBody Incidencia incidencia) {
        return ResponseEntity.ok(incidenciaService.reportar(incidencia));
    }
	
    // 2. Obtener por ID 
    @GetMapping("/{id}")
    public ResponseEntity<Incidencia> obtenerPorId(@PathVariable String id) {
         Incidencia incidencia = incidenciaService.obtenerPorId(id);
         if (incidencia != null) {
             return ResponseEntity.ok(incidencia);
         }
         return ResponseEntity.notFound().build();
    }

    // 3. Listar todas
    @GetMapping
    public ResponseEntity<List<Incidencia>> listarTodas() {
        return ResponseEntity.ok(incidenciaService.listarTodas());
    }

    // 4. Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Incidencia> actualizar(@PathVariable String id, @RequestBody Incidencia incidencia) {
        if (incidenciaService.obtenerPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        incidencia.setId(id);
        return ResponseEntity.ok(incidenciaService.reportar(incidencia)); 
    }

    // 5. Borrar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable String id) {
        incidenciaService.borrar(id);
        return ResponseEntity.noContent().build();
    }
    
    // 6.  Incidencias Recientes
    @GetMapping("/recientes")
    @PreAuthorize("hasRole('CONDUCTOR')")
    public ResponseEntity<List<Incidencia>> obtenerRecientes(org.springframework.security.core.Authentication auth) {
        return ResponseEntity.ok(incidenciaService.listarIncidenciasRecientes(auth.getName()));
    }
}
