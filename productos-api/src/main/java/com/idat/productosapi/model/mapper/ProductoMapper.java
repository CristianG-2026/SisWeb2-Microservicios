package com.idat.productosapi.model.mapper;

import com.idat.productosapi.model.dto.ProductoDTO;
import com.idat.productosapi.model.entity.Producto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    ProductoDTO toDTO(Producto producto);

    Producto toEntity(ProductoDTO productoDTO);
}