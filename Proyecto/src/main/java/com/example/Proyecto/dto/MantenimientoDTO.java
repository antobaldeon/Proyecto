package com.example.Proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MantenimientoDTO {

    private Long id;
    private LocalDate fecha;
    private String observaciones;
    private LocalDate proximoMant;
    private Long tallerId;
}
