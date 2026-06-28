package com.idat.categoriasapi.model.mapper;

import com.idat.categoriasapi.model.dto.CategoriaDTO;
import com.idat.categoriasapi.model.entity.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    CategoriaDTO toDTO(Categoria categoria);

    Categoria toEntity(CategoriaDTO categoriaDTO);

}