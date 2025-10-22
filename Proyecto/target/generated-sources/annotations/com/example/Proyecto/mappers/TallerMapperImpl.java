package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.TallerDTO;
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
public class TallerMapperImpl implements TallerMapper {

    @Override
    public TallerDTO toDTO(Taller entity) {
        if ( entity == null ) {
            return null;
        }

        TallerDTO tallerDTO = new TallerDTO();

        tallerDTO.setId( entity.getId() );
        tallerDTO.setNombre( entity.getNombre() );
        tallerDTO.setDireccion( entity.getDireccion() );
        tallerDTO.setTelefono( entity.getTelefono() );
        tallerDTO.setResponsable( entity.getResponsable() );

        return tallerDTO;
    }

    @Override
    public Taller toEntity(TallerDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Taller.TallerBuilder taller = Taller.builder();

        taller.id( dto.getId() );
        taller.nombre( dto.getNombre() );
        taller.direccion( dto.getDireccion() );
        taller.telefono( dto.getTelefono() );
        taller.responsable( dto.getResponsable() );

        return taller.build();
    }

    @Override
    public List<TallerDTO> toDTOs(List<Taller> list) {
        if ( list == null ) {
            return null;
        }

        List<TallerDTO> list1 = new ArrayList<TallerDTO>( list.size() );
        for ( Taller taller : list ) {
            list1.add( toDTO( taller ) );
        }

        return list1;
    }

    @Override
    public List<Taller> toEntityList(List<TallerDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Taller> list1 = new ArrayList<Taller>( list.size() );
        for ( TallerDTO tallerDTO : list ) {
            list1.add( toEntity( tallerDTO ) );
        }

        return list1;
    }
}
