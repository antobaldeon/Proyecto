package com.example.Proyecto.controller.general;

import com.example.Proyecto.dto.MantenimientoDTO;
import com.example.Proyecto.service.service.MantenimientoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/mantenimiento")
public class MantenimientoController {

    private final MantenimientoService mantenimientoService;

    public MantenimientoController(MantenimientoService mantenimientoService) {
        this.mantenimientoService = mantenimientoService;
    }

    @GetMapping
    public ResponseEntity<List<MantenimientoDTO>> listarTodos() {
        try {
            return ResponseEntity.ok(mantenimientoService.findAll());
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MantenimientoDTO> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(mantenimientoService.findById(id));
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<MantenimientoDTO> crear(@RequestBody MantenimientoDTO dto) {
        try {
            MantenimientoDTO nuevo = mantenimientoService.create(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MantenimientoDTO> actualizar(@PathVariable Long id, @RequestBody MantenimientoDTO dto) {
        try {
            return ResponseEntity.ok(mantenimientoService.update(id, dto));
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            mantenimientoService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
