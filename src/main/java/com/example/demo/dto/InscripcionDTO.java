package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InscripcionDTO {
    private String id;
    private String matriculaCamion;
    private String descripcionMercancia;
    private LocalDateTime fechaInscripcion;
    private String estado;
}
