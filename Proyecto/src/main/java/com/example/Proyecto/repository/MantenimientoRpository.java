package com.example.Proyecto.repository;

import com.example.Proyecto.entity.Mantenimiento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MantenimientoRpository extends JpaRepository<Mantenimiento, Long> {

    Long id(Long id);
}
