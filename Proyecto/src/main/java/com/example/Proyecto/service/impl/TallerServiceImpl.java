package com.example.Proyecto.service.impl;

import com.example.Proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.Proyecto.dto.TallerDTO;
import com.example.Proyecto.entity.Taller;
import com.example.Proyecto.mappers.TallerMapper;
import com.example.Proyecto.repository.TallerRepository;
import com.example.Proyecto.service.service.TallerService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TallerServiceImpl implements TallerService {

    private final TallerRepository tallerRepository;
    private final TallerMapper tallerMapper;

    public TallerServiceImpl(TallerRepository tallerRepository, TallerMapper tallerMapper) {
        this.tallerRepository = tallerRepository;
        this.tallerMapper = tallerMapper;
    }

    @Override
    public TallerDTO create(TallerDTO tallerDTO) throws ServiceException {
        try {
            Taller taller = tallerMapper.toEntity(tallerDTO);
            Taller saved = tallerRepository.save(taller);
            return tallerMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear taller: " + e.getMessage());
        }
    }

    @Override
    public TallerDTO update(Long aLong, TallerDTO tallerDTO) throws ServiceException {
        try {
            Taller taller = tallerRepository.findById(aLong)
                    .orElseThrow(() -> new ResourceNotFoundException("No se encontró el taller con ID: "));

            taller.setNombre(tallerDTO.getNombre());
            taller.setDireccion(tallerDTO.getDireccion());
            taller.setTelefono(tallerDTO.getTelefono());
            taller.setResponsable(tallerDTO.getResponsable());

            return tallerMapper.toDTO(tallerRepository.save(taller));
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar taller: " + e.getMessage(), e);
        }
    }

    @Override
    public TallerDTO findById(Long aLong) throws ServiceException {
        try {
            Taller taller = tallerRepository.findById(aLong)
                    .orElseThrow(() -> new ServiceException("Taller no encontrado con ID " ));
            return tallerMapper.toDTO(taller);
        } catch (Exception e) {
            throw new ServiceException("Error al obtener el taller con ID " + e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!tallerRepository.existsById(aLong)) {
                throw new ServiceException("Taller no existe con ID " );
            }
            tallerRepository.deleteById(aLong);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el taller con ID " + e);
        }

    }

    @Override
    public List<TallerDTO> findAll() throws ServiceException {
        try {
            return tallerMapper.toDTOs(tallerRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las materias " + e);
        }

    }
}
