package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.MantenimientoDTO;
import com.example.Proyecto.entity.Mantenimiento;
import com.example.Proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = {TallerMapper.class})
public interface MantenimientoMapper extends BaseMappers<Mantenimiento, MantenimientoDTO> {

    @Mapping(source = "taller.id", target = "tallerId")
    MantenimientoDTO toDTO(Mantenimiento mantenimiento);

    @Mapping(source = "tallerId", target = "taller.id")
    Mantenimiento toEntity(MantenimientoDTO mantenimientoDTO);
}
