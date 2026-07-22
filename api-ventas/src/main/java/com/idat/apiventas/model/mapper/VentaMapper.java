package com.idat.apiventas.model.mapper;

import com.idat.apiventas.model.dto.VentaRequest;
import com.idat.apiventas.model.dto.VentaResponse;
import com.idat.apiventas.model.entity.Venta;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VentaMapper {

    Venta toEntity(VentaRequest request);

    VentaResponse toResponse(Venta venta);

}