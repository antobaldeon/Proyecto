package com.example.Proyecto.service.impl;

import com.example.Proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.Proyecto.dto.Empresa_soatDTO;
import com.example.Proyecto.entity.Empresa_soat;
import com.example.Proyecto.entity.Mantenimiento;
import com.example.Proyecto.mappers.Empresa_soatMapper;
import com.example.Proyecto.mappers.MantenimientoMapper;
import com.example.Proyecto.repository.Empresa_soatRepository;
import com.example.Proyecto.repository.MantenimientoRpository;
import com.example.Proyecto.service.service.Empresa_soatService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Empresa_soatServiceImpl implements Empresa_soatService {


    private final Empresa_soatRepository empresaSoatRepository;
    private final Empresa_soatMapper empresa_soatMapper;


    public Empresa_soatServiceImpl(Empresa_soatRepository empresaSoatRepository, Empresa_soatMapper empresaSoatMapper, Empresa_soatMapper empresa_soatMapper) {
        this.empresaSoatRepository = empresaSoatRepository;
        this.empresa_soatMapper = empresa_soatMapper;
    }

    @Override
    public Empresa_soatDTO create(Empresa_soatDTO empresaSoatDTO) throws ServiceException {

        try {
            Empresa_soat entity = empresa_soatMapper.toEntity(empresaSoatDTO);
            return empresa_soatMapper.toDTO(empresaSoatRepository.save(entity));
        } catch (Exception e) {
            throw new ServiceException("Error al crear empresa SOAT: " + e.getMessage());
        }
    }

    @Override
    public Empresa_soatDTO update(Long aLong, Empresa_soatDTO empresaSoatDTO) throws ServiceException {
        try {
            Empresa_soat empresa = empresaSoatRepository.findById(aLong)
                    .orElseThrow(() -> new ServiceException("No se encontró la empresa SOAT con ID "));

            empresa.setNombre(empresaSoatDTO.getNombre());

            return empresa_soatMapper.toDTO(empresaSoatRepository.save(empresa));
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar empresa SOAT: " + e.getMessage());
        }
    }

    @Override
    public Empresa_soatDTO findById(Long aLong) throws ServiceException {
        try {
            Empresa_soat empresa = empresaSoatRepository.findById(aLong)
                    .orElseThrow(() -> new ServiceException("Empresa SOAT no encontrada con ID "));
            return empresa_soatMapper.toDTO(empresa);
        } catch (Exception e) {
            throw new ServiceException("Error al obtener empresa SOAT con ID: " + e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!empresaSoatRepository.existsById(aLong)) {
                throw new ServiceException("Empresa SOAT no existe con ID: ");
            }
            empresaSoatRepository.deleteById(aLong);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar empresa SOAT con ID: " + e);
        }
    }

    @Override
    public List<Empresa_soatDTO> findAll() throws ServiceException {
        try {
            return empresa_soatMapper.toDTOs(empresaSoatRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las materias " + e);
        }
    }
}
