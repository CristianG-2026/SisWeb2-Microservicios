package com.idat.apiventas.service;

import com.idat.apiventas.model.dto.VentaRequest;
import com.idat.apiventas.model.dto.VentaResponse;

import java.util.List;

public interface VentaService {

    VentaResponse guardar(VentaRequest request);

    List<VentaResponse> listar();

    VentaResponse buscarPorId(Long id);

    VentaResponse actualizar(Long id, VentaRequest request);

    void eliminar(Long id);

}