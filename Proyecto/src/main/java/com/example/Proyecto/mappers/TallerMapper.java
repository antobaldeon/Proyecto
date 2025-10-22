package com.example.Proyecto.mappers;

import com.example.Proyecto.dto.TallerDTO;
import com.example.Proyecto.entity.Taller;
import com.example.Proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface TallerMapper extends BaseMappers<Taller, TallerDTO> {
}
