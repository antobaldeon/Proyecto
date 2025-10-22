package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.Empresa_soatDTO;
import com.example.Proyecto.entity.Empresa_soat;
import com.example.Proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface Empresa_soatMapper extends BaseMappers<Empresa_soat, Empresa_soatDTO> {
}
