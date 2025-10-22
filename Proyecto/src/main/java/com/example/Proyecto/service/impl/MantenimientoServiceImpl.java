package com.example.Proyecto.service.impl;

import com.example.Proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.Proyecto.dto.MantenimientoDTO;
import com.example.Proyecto.entity.Mantenimiento;
import com.example.Proyecto.mappers.MantenimientoMapper;
import com.example.Proyecto.repository.MantenimientoRpository;
import com.example.Proyecto.service.service.MantenimientoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MantenimientoServiceImpl implements MantenimientoService {

    private final MantenimientoRpository mantenimientoRepository;
    private final MantenimientoMapper mantenimientoMapper;

    public MantenimientoServiceImpl(MantenimientoRpository mantenimientoRepository, MantenimientoMapper mantenimientoMapper) {
        this.mantenimientoRepository = mantenimientoRepository;
        this.mantenimientoMapper = mantenimientoMapper;
    }


    @Override
    public MantenimientoDTO create(MantenimientoDTO mantenimientoDTO) throws ServiceException {
        try {
            Mantenimiento entity = mantenimientoMapper.toEntity(mantenimientoDTO);
            return mantenimientoMapper.toDTO(mantenimientoRepository.save(entity));
        } catch (Exception e) {
            throw new ServiceException("Error al crear mantenimiento: " + e.getMessage(), e);
        }
    }

    @Override
    public MantenimientoDTO update(Long aLong, MantenimientoDTO mantenimientoDTO) throws ServiceException {
        try {
            Mantenimiento mantenimiento = mantenimientoRepository.findById(aLong)
                    .orElseThrow(() -> new ServiceException("No se encontró el mantenimiento con ID "));

            mantenimiento.setFecha(mantenimientoDTO.getFecha());
            mantenimiento.setObservaciones(mantenimientoDTO.getObservaciones());
            mantenimiento.setProximoMant(mantenimientoDTO.getProximoMant());

            return mantenimientoMapper.toDTO(mantenimientoRepository.save(mantenimiento));
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar mantenimiento: " + e.getMessage());
        }
    }

    @Override
    public MantenimientoDTO findById(Long aLong) throws ServiceException {
        try {
            Mantenimiento mantenimiento = mantenimientoRepository.findById(aLong)
                    .orElseThrow(() -> new ServiceException("No existe el mantenimiento con ID "));
            return mantenimientoMapper.toDTO(mantenimiento);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar mantenimiento: " + e.getMessage());
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!mantenimientoRepository.existsById(aLong)) {
                throw new ServiceException("Mantenimiento no encontrado con ID");
            }
            mantenimientoRepository.deleteById(aLong);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar mantenimiento: " + e.getMessage());
        }

    }

    @Override
    public List<MantenimientoDTO> findAll() throws ServiceException {
        try {
            return mantenimientoMapper.toDTOs(mantenimientoRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las materias " + e);
        }
    }
}
