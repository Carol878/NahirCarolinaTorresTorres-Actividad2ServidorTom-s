package com.example.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import lombok.Data;

@Data
@Document(collection = "camiones")
public class Camion {

    @Id
    private String id;
       
    @DocumentReference(lazy = true) 
    private Usuario conductor;

    private String matricula;
    private String modelo;
    private Double capacidadKg;
    private EstadoCamion estado;
    
    public void setConductorId(String id) {
        if (this.conductor == null) {
            this.conductor = new Usuario();
        }
        this.conductor.setId(id);
    }

    // Si conductor es null, ahora devolvemos null en vez de fallar.
    public String getConductorId() {
        if (this.conductor != null) {
            return this.conductor.getId();
        }
        return null; 
    }

}
