package com.example.FitLife.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class rutina {
    private int id;
    private String usuario;
    private String tipoEntrenamiento;
    private int duracionMinutos;
    private String dificultad;
    private String fechaCreacion;
    private String estado;
}
