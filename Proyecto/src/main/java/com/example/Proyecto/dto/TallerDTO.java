package com.example.Proyecto.dto;

import com.example.Proyecto.entity.Mantenimiento;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TallerDTO {
    private Long id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String responsable;
    private List<MantenimientoDTO> mantenimiento;
}
