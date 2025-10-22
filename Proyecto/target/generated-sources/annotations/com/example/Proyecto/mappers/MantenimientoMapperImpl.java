package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.MantenimientoDTO;
import com.example.Proyecto.entity.Mantenimiento;
import com.example.Proyecto.entity.Taller;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-22T16:25:18-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class MantenimientoMapperImpl implements MantenimientoMapper {

    @Override
    public List<MantenimientoDTO> toDTOs(List<Mantenimiento> list) {
        if ( list == null ) {
            return null;
        }

        List<MantenimientoDTO> list1 = new ArrayList<MantenimientoDTO>( list.size() );
        for ( Mantenimiento mantenimiento : list ) {
            list1.add( toDTO( mantenimiento ) );
        }

        return list1;
    }

    @Override
    public List<Mantenimiento> toEntityList(List<MantenimientoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Mantenimiento> list1 = new ArrayList<Mantenimiento>( list.size() );
        for ( MantenimientoDTO mantenimientoDTO : list ) {
            list1.add( toEntity( mantenimientoDTO ) );
        }

        return list1;
    }

    @Override
    public MantenimientoDTO toDTO(Mantenimiento mantenimiento) {
        if ( mantenimiento == null ) {
            return null;
        }

        MantenimientoDTO mantenimientoDTO = new MantenimientoDTO();

        mantenimientoDTO.setTallerId( mantenimientoTallerId( mantenimiento ) );
        mantenimientoDTO.setId( mantenimiento.getId() );
        mantenimientoDTO.setFecha( mantenimiento.getFecha() );
        mantenimientoDTO.setObservaciones( mantenimiento.getObservaciones() );
        mantenimientoDTO.setProximoMant( mantenimiento.getProximoMant() );

        return mantenimientoDTO;
    }

    @Override
    public Mantenimiento toEntity(MantenimientoDTO mantenimientoDTO) {
        if ( mantenimientoDTO == null ) {
            return null;
        }

        Mantenimiento.MantenimientoBuilder mantenimiento = Mantenimiento.builder();

        mantenimiento.taller( mantenimientoDTOToTaller( mantenimientoDTO ) );
        mantenimiento.id( mantenimientoDTO.getId() );
        mantenimiento.fecha( mantenimientoDTO.getFecha() );
        mantenimiento.observaciones( mantenimientoDTO.getObservaciones() );
        mantenimiento.proximoMant( mantenimientoDTO.getProximoMant() );

        return mantenimiento.build();
    }

    private Long mantenimientoTallerId(Mantenimiento mantenimiento) {
        Taller taller = mantenimiento.getTaller();
        if ( taller == null ) {
            return null;
        }
        return taller.getId();
    }

    protected Taller mantenimientoDTOToTaller(MantenimientoDTO mantenimientoDTO) {
        if ( mantenimientoDTO == null ) {
            return null;
        }

        Taller.TallerBuilder taller = Taller.builder();

        taller.id( mantenimientoDTO.getTallerId() );

        return taller.build();
    }
}
