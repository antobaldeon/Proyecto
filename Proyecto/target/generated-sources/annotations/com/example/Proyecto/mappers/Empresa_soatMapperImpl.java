package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.Empresa_soatDTO;
import com.example.Proyecto.entity.Empresa_soat;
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
public class Empresa_soatMapperImpl implements Empresa_soatMapper {

    @Override
    public Empresa_soatDTO toDTO(Empresa_soat entity) {
        if ( entity == null ) {
            return null;
        }

        Empresa_soatDTO empresa_soatDTO = new Empresa_soatDTO();

        empresa_soatDTO.setId( entity.getId() );
        empresa_soatDTO.setNombre( entity.getNombre() );

        return empresa_soatDTO;
    }

    @Override
    public Empresa_soat toEntity(Empresa_soatDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Empresa_soat.Empresa_soatBuilder empresa_soat = Empresa_soat.builder();

        empresa_soat.id( dto.getId() );
        empresa_soat.nombre( dto.getNombre() );

        return empresa_soat.build();
    }

    @Override
    public List<Empresa_soatDTO> toDTOs(List<Empresa_soat> list) {
        if ( list == null ) {
            return null;
        }

        List<Empresa_soatDTO> list1 = new ArrayList<Empresa_soatDTO>( list.size() );
        for ( Empresa_soat empresa_soat : list ) {
            list1.add( toDTO( empresa_soat ) );
        }

        return list1;
    }

    @Override
    public List<Empresa_soat> toEntityList(List<Empresa_soatDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Empresa_soat> list1 = new ArrayList<Empresa_soat>( list.size() );
        for ( Empresa_soatDTO empresa_soatDTO : list ) {
            list1.add( toEntity( empresa_soatDTO ) );
        }

        return list1;
    }
}
